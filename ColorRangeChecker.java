package code;

public class ColorRangeChecker 
{

   public static String getSpectrumRange(double var0) 
   {
      if (var0 >= 400.0 && var0 <= 790.0) 
      {
         return "Visible Spectrum";
      } 
      else 
      {
         return var0 < 400.0 ? "Infrared (IR)" : "Ultraviolet (UV)";
      }
   }

   public static String getFrequencyRangeFromColor(String color) 
   {
        color = color.toLowerCase();
        switch (color) 
        {
            case "violet":
                return "670 - 790 THz";
            case "blue": 
                return "620 - 669 THz";
            case "cyan": 
                return "600 - 619 THz";
            case "green": 
                return "530 - 599 THz";
            case "yellow": 
                return "510 - 529 THz";
            case "orange":  
                return "480 - 509 THz";
            case "red":     
                return "400 - 479 THz";
            default: 
                return "Color not in visible spectrum or not recognized.";
        }
    }
}
