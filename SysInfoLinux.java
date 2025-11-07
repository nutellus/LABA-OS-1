import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SysInfoLinux {
    public static void main(String[] args) throws Exception {
        System.out.println("=== System Info (Linux) ===\n");

        System.out.println("OS: " + exec("lsb_release -d | cut -f2"));
        System.out.println("Kernel: " + exec("uname -sr"));
        System.out.println("Architecture: " + exec("uname -m"));
        System.out.println("Hostname: " + exec("hostname"));
        System.out.println("User: " + exec("whoami"));

        System.out.println("\n--- Memory ---");
        System.out.println(exec("free -m"));

        System.out.println("--- CPU ---");
        System.out.println("Cores: " + exec("nproc"));
        System.out.println("Load average: " + exec("cat /proc/loadavg"));

        System.out.println("\n--- Disks ---");
        System.out.println(exec("df -h --output=source,fstype,size,used,avail,target"));

        System.out.println("--- Virtual Memory (swap/available) ---");
        System.out.println(exec("grep -E 'VmallocTotal|SwapTotal|SwapFree' /proc/meminfo"));
    }

    // Универсальный метод для запуска команд Linux и возврата их вывода
    private static String exec(String cmd) throws Exception {
        Process process = new ProcessBuilder("bash", "-c", cmd).start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }
        process.waitFor();
        return output.toString().trim();
    }
}
