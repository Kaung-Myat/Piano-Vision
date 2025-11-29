import cv2
import mediapipe as mp
import socket
import json

# 1. Setup Network (UDP) to talk to Java
sock = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
serverAddressPort = ("127.0.0.1", 5005) # Send to localhost port 5005

# 2. Setup MediaPipe Hand AI
mp_hands = mp.solutions.hands
hands = mp_hands.Hands(max_num_hands=1, min_detection_confidence=0.7)
mp_draw = mp.solutions.drawing_utils

cap = cv2.VideoCapture(0)

print("AI Tracker Started... Press 'q' to quit.")

while True:
    success, img = cap.read()
    if not success: break

    img = cv2.flip(img, 1)

    # Convert to RGB for AI
    imgRGB = cv2.cvtColor(img, cv2.COLOR_BGR2RGB)
    results = hands.process(imgRGB)

    data = {}

    if results.multi_hand_landmarks:
        for hand_landmarks in results.multi_hand_landmarks:
            # We only care about fingertips for the piano
            fingers = []

            # Get image dimensions to normalize coordinates
            h, w, c = img.shape

            for id in [4, 8, 12, 16, 20]:
                lm = hand_landmarks.landmark[id]
                cx, cy = int(lm.x * w), int(lm.y * h)
                fingers.append({"id": id, "x": cx, "y": cy})

            data["fingers"] = fingers

            mp_draw.draw_landmarks(img, hand_landmarks, mp_hands.HAND_CONNECTIONS)

    # Send JSON data to Java
    message = json.dumps(data)
    sock.sendto(str.encode(message), serverAddressPort)

    cv2.imshow("Python AI View", img)
    if cv2.waitKey(1) & 0xFF == ord('q'):
        break

cap.release()
cv2.destroyAllWindows()