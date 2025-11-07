import java.io.File;
import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import com.sun.management.OperatingSystemMXBean;

public class SysInfoWinAPI {
    public static void main(String[] args) {
        try {
            // ОС
            System.out.println("OS: " + System.getProperty("os.name") + " " + System.getProperty("os.version"));

            // Имя ПК и пользователя
            String host = "unknown";
            try { host = InetAddress.getLocalHost().getHostName(); } catch (Exception ignored) {}
            System.out.println("Computer Name: " + host);
            System.out.println("User: " + System.getProperty("user.name"));

            // Архитектура и процессоры
            System.out.println("Architecture: " + System.getProperty("os.arch"));
            OperatingSystemMXBean os = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
            System.out.println("Processors: " + os.getAvailableProcessors());

            // Память (MB)
            long totalMB = os.getTotalPhysicalMemorySize() / (1024 * 1024);
            long freeMB  = os.getFreePhysicalMemorySize()  / (1024 * 1024);
            long usedMB  = totalMB - freeMB;
            double load = totalMB > 0 ? (usedMB * 100.0 / totalMB) : 0.0;

            System.out.println("RAM: " + usedMB + " MB / " + totalMB + " MB");
            System.out.printf("Memory Load: %.0f%%%n", load);

            // "Виртуальная память" в терминах Java = committed VM (не размер pagefile!)
            long committedVM = os.getCommittedVirtualMemorySize() / (1024 * 1024);
            System.out.println("Virtual Memory (committed): " + committedVM + " MB");

            // Логические диски
            System.out.println("\nDrives:");
            for (File root : File.listRoots()) {
                long totalGB = root.getTotalSpace() / (1024L * 1024L * 1024L);
                long freeGB  = root.getFreeSpace()  / (1024L * 1024L * 1024L);
                System.out.printf(" - %s  %d GB free / %d GB total%n", root.getPath(), freeGB, totalGB);
            }
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}
