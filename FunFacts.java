package code;
public class FunFacts 
{
    public static String getFunFactsByColor(String color) 
    {
        String facts;

        switch (color.toLowerCase()) 
        {
            case "violet": 
            {
                facts = "Stone: Amethyst\nEmotion: Wisdom\nNote: B";
                break;
            }
            case "blue": 
            {
                facts = "Stone: Sapphire\nEmotion: Calm\nNote: A";
                break;
            }
            case "cyan": 
            {
                facts = "Stone: Aquamarine\nEmotion: Clarity\nNote: G";
                break;
            }
            case "green": 
            {
                facts = "Stone: Emerald\nEmotion: Growth\nNote: F";
                break;
            }
            case "yellow": 
            {
                facts = "Stone: Topaz\nEmotion: Joy\nNote: E";
                break;
            }
            case "orange": 
            {
                facts = "Stone: Carnelian\nEmotion: Energy\nNote: D";
                break;
            }
            case "red": 
            {
                facts = "Stone: Ruby\nEmotion: Passion\nNote: C";
                break;
            }
            default: 
            {
                facts = "No fun facts available for this color.";
                break;
            }
        }

        return facts;
    }
}

