package code;

public class FrequencyConverter
{
    public static int frequencyToWavelength(int frequencyTHz)
    {
        if (frequencyTHz <= 0) throw new IllegalArgumentException("Frequency must be greater than 0 THz");
        return (int) (300000.0 / frequencyTHz);
    }

    public static int wavelengthToFrequency(int wavelengthNm)
    {
        if (wavelengthNm <= 0) throw new IllegalArgumentException("Wavelength must be greater than 0 nm");
        return (int) (300000.0 / wavelengthNm);  
    }
}