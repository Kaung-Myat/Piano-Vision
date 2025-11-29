package com.musicfamily;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.ArrayList;
import java.util.List;

public class VisionService implements Runnable {

    public static List<Point> currentFingers = new ArrayList<>();
    private boolean running = true;

    // A simple Point class since we aren't using OpenCV in Java anymore
    public static class Point {
        public double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    @Override
    public void run() {
        try {
            // Listen on Port 5005
            DatagramSocket socket = new DatagramSocket(5005);
            byte[] buffer = new byte[1024];

            System.out.println("Java is listening for AI data on port 5005...");

            while (running) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String received = new String(packet.getData(), 0, packet.getLength());
                parseData(received);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void parseData(String jsonString) {
        try {
            JSONObject obj = new JSONObject(jsonString);
            if (obj.has("fingers")) {
                JSONArray arr = obj.getJSONArray("fingers");
                List<Point> newFingers = new ArrayList<>();

                // Python sends them in order: Thumb(4), Index(8), Middle(12), Ring(16), Pinky(20)
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject f = arr.getJSONObject(i);
                    newFingers.add(new Point(f.getInt("x"), f.getInt("y")));
                }

                // Atomic update to prevent threading errors
                synchronized (this) {
                    currentFingers = newFingers;
                }
            } else {
                // Empty data means no hand
                synchronized (this) {
                    currentFingers.clear();
                }
            }
        } catch (Exception e) {
            // Ignore bad packets
        }
    }

    public List<Point> getFingers() {
        synchronized (this) {
            return new ArrayList<>(currentFingers);
        }
    }
}