package utilities;

import org.openqa.selenium.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static String takeScreenshot(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path = "screenshots/" + testName + "_" + timestamp + ".png";

        try {
            File folder = new File("screenshots");
            if (!folder.exists()) {
                folder.mkdir();
            }

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            Files.copy(src.toPath(), dest.toPath());

        } catch (IOException e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }

        return path;
    }
}