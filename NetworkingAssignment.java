package NetworkingAssignment;

public class NetworkingAssignment {

    static class Packet {

        private static int nextId = 101;

        String packetId;
        String sourceIP;
        String destinationIP;
        String protocol;

        Packet(String sourceIP, String destinationIP,
               String protocol) {

            if (!isValidIPv4(sourceIP) ||
                    !isValidIPv4(destinationIP)) {
                throw new IllegalArgumentException(
                        "Invalid IPv4 address!");
            }

            protocol = protocol.toUpperCase();

            if (!protocol.equals("TCP") &&
                    !protocol.equals("UDP") &&
                    !protocol.equals("ICMP")) {
                throw new IllegalArgumentException(
                        "Invalid protocol!");
            }

            this.packetId = "P" + nextId++;
            this.sourceIP = sourceIP;
            this.destinationIP = destinationIP;
            this.protocol = protocol;
        }

        static boolean isValidIPv4(String ip) {

            String[] parts = ip.split("\\.", -1);

            if (parts.length != 4) {
                return false;
            }

            for (String part : parts) {

                if (part.isEmpty()) {
                    return false;
                }

                for (char c : part.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        return false;
                    }
                }

                try {
                    int number = Integer.parseInt(part);

                    if (number < 0 || number > 255) {
                        return false;
                    }

                } catch (NumberFormatException e) {
                    return false;
                }
            }

            return true;
        }

        public String toString() {

            return packetId +
                    " | Source IP: " + sourceIP +
                    " | Destination IP: " + destinationIP +
                    " | Protocol: " + protocol;
        }
    }

    static class PacketQueue {

        private Packet[] queue;
        private int front;
        private int count;

        PacketQueue() {
            queue = new Packet[4];
            front = 0;
            count = 0;
        }

        public boolean isEmpty() {
            return count == 0;
        }

        public boolean isFull() {
            return count == queue.length;
        }

        public int size() {
            return count;
        }

        public int getCapacity() {
            return queue.length;
        }

        public int getFront() {
            return front;
        }

        public int getRear() {

            if (isEmpty()) {
                return -1;
            }

            return (front + count - 1) % queue.length;
        }

        public void expandCapacity() {

            Packet[] newQueue =
                    new Packet[queue.length * 2];

            for (int i = 0; i < count; i++) {

                newQueue[i] =
                        queue[(front + i) % queue.length];
            }

            queue = newQueue;
            front = 0;

            System.out.println(
                    "Capacity expanded to: " + queue.length);
        }

        public void enqueue(Packet packet) {

            if (isFull()) {
                expandCapacity();
            }

            int rear =
                    (front + count) % queue.length;

            queue[rear] = packet;
            count++;

            System.out.println(
                    packet.packetId + " added successfully.");
        }

        public Packet dequeue() {

            if (isEmpty()) {

                System.out.println("Queue is empty!");
                return null;
            }

            Packet removed = queue[front];

            queue[front] = null;

            front = (front + 1) % queue.length;

            count--;

            if (count == 0) {
                front = 0;
            }

            System.out.println(
                    removed.packetId + " removed.");

            return removed;
        }

        public void displayAll() {

            if (isEmpty()) {

                System.out.println("No packets waiting.");
                return;
            }

            System.out.println("\nWaiting Packets:");

            for (int i = 0; i < count; i++) {

                int index =
                        (front + i) % queue.length;

                System.out.println(queue[index]);
            }
        }
    }

    public static void main(String[] args) {

        PacketQueue pq = new PacketQueue();

        System.out.println("======================================");
        System.out.println(" NETWORK PACKET QUEUE MANAGEMENT");
        System.out.println("======================================");

        System.out.println("Name: cabdimaalik xassan aadam");
        System.out.println("ID: C6240442");
        System.out.println("Class: CnS241");
        System.out.println("Hall: 6");
        System.out.println("======================================");

        System.out.println("\n========== STEP 1 ==========");

        System.out.println("Initial Size: " + pq.size());
        System.out.println("Is Empty: " + pq.isEmpty());

        pq.dequeue();

        Packet p101 = new Packet(
                "192.168.1.10",
                "192.168.1.20", "TCP");

        Packet p102 = new Packet(
                "192.168.1.11",
                "192.168.1.21", "UDP");

        Packet p103 = new Packet(
                "192.168.1.12",
                "192.168.1.22", "ICMP");

        Packet p104 = new Packet(
                "192.168.1.13",
                "192.168.1.23", "TCP");

        Packet p105 = new Packet(
                "192.168.1.14",
                "192.168.1.24", "UDP");

        Packet p106 = new Packet(
                "192.168.1.15",
                "192.168.1.25", "TCP");

        Packet p107 = new Packet(
                "192.168.1.16",
                "192.168.1.26", "ICMP");

        System.out.println("\n========== STEP 2 ==========");

        pq.enqueue(p101);
        pq.enqueue(p102);
        pq.enqueue(p103);
        pq.enqueue(p104);

        System.out.println("Size: " + pq.size());
        System.out.println("Is Full: " + pq.isFull());
        System.out.println("Capacity: " + pq.getCapacity());

        System.out.println("\n========== STEP 3 ==========");

        pq.dequeue();
        pq.dequeue();

        System.out.println("Size: " + pq.size());

        System.out.println("\n========== STEP 4 ==========");

        pq.enqueue(p105);
        pq.enqueue(p106);

        System.out.println("Size: " + pq.size());
        System.out.println("Front: " + pq.getFront());
        System.out.println("Rear: " + pq.getRear());

        System.out.println("\n========== STEP 5 ==========");

        pq.enqueue(p107);

        System.out.println("Size: " + pq.size());
        System.out.println("Capacity: " + pq.getCapacity());

        System.out.println("\n========== STEP 6 ==========");

        pq.displayAll();

        System.out.println("\nRemoving all packets:");

        while (!pq.isEmpty()) {
            pq.dequeue();
        }

        System.out.println("Final Size: " + pq.size());
        System.out.println("Is Empty: " + pq.isEmpty());

        System.out.println("\n========== STEP 7 ==========");

        pq.enqueue(p103);
        pq.enqueue(p104);

        System.out.println("Before Expansion:");

        pq.displayAll();

        int oldSize = pq.size();
        int oldCapacity = pq.getCapacity();

        System.out.println("Old Capacity: " + oldCapacity);
        System.out.println("Old Size: " + oldSize);

        pq.expandCapacity();

        System.out.println("New Capacity: " + pq.getCapacity());
        System.out.println("New Size: " + pq.size());

        System.out.println(
                "Size Unchanged: " +
                        (oldSize == pq.size()));

        System.out.println("After Expansion:");

        pq.displayAll();

        System.out.println("\n======================================");
        System.out.println(" ASSIGNMENT COMPLETED SUCCESSFULLY");
        System.out.println("======================================");
    }
}
