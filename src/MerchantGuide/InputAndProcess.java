package MerchantGuide;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InputAndProcess {
    public static final String NO_IDEA = "I have no idea what you are talking about!";

    public static Map<String, Roman> romanMap = new HashMap<>();
    public static Map<String, Double> soldValue = new HashMap<>();

    public void prcessInput(String input) throws Exception {
        input = input.toUpperCase();
        String[] words = input.split("\\s+");

        List<String> inputs = Display.inputs;
        List<String> outputs = Display.outputs;

        if (input.startsWith(Display.HOW_MANY_CREDITS_IS)) {
            inputs.add(input);
            outputs.add(String.valueOf(generateCreditValue(
                    Arrays.copyOfRange(words, 4, words.length -1))));
        } else if (input.startsWith(Display.HOW_MUCH_IS)) {
            inputs.add(input);
            outputs.add(String.valueOf(generateGalacticUnitToNumericValue(
                    Arrays.copyOfRange(words, 3, words.length -1))));
        } else if (input.contains(Display.IS.trim()) && !input.contains(Display.CREDITS.trim())) {
            mapInterGalacticToRomanUnits(words);
        } else if (input.contains(Display.IS.trim()) && input.contains(Display.CREDITS.trim())) {
            generateObjectSoldPerUnitMap(words);
        } else {
            inputs.add(input);
            outputs.add(NO_IDEA);
        }
    }

    /**
     * Receives inputs of the form "glob is I"
     * maps the alien language to the RomanType
     * @param arr
     */
    private void mapInterGalacticToRomanUnits(String[] arr){
        try{
            romanMap.put(arr[0], Roman.valueOf(arr[2]));
        }
        catch(IllegalArgumentException e){
            System.out.println("This type of Roman is not defined, exiting the program " + e);
        }
    }

    /**
     * Receives input of the form "glob glob Silver is 34 Credits"
     * Creates a map of the object sold and (value/unit)
     * returns -1 in case of a validation error
     * @param arr
     * @return
     * @throws Exception
     */
    private int generateObjectSoldPerUnitMap(String[] arr) throws Exception{
        StringBuilder romanNumeral = new StringBuilder();
        int i;
        for(i = 0; i<arr.length; i++){
            Roman roman = romanMap.get(arr[i]);
            if(roman != null){
                romanNumeral.append(roman.getDisplay());
            }
            else
                break;
        }

        int value = RomanValidator.validateRoman(romanNumeral.toString());
        if(value == -1)
            return -1;
        String objectName = arr[i];
        int credit = Integer.parseInt(arr[i + 2]);

        soldValue.put(objectName, (double)credit/value);
        return 1;
    }

    /**
     * Receives input of the form "pish tegj glob glob" for questions like "how much is pish tegj glob glob ?"
     * returns -1 in case of validation exception
     * @param arr
     * @return
     * @throws Exception
     */
    private int generateGalacticUnitToNumericValue(String[] arr){

        try {
            String romanNumeral = generateRomanFromGalacticUnit(arr);

            if(romanNumeral == null)
                return -1;

            return  RomanValidator.validateRoman(romanNumeral.toString());
        } catch (Exception e) {
            return -1;
        }

    }


    /**
     * Receives input of the form "glob prok Silver" for questions like "how many Credits is glob prok Silver ?"
     * returns -1 in case of validation exception
     * @param arr
     * @return
     * @throws Exception
     */
    private Double generateCreditValue(String[] arr){
        int currentValue = generateGalacticUnitToNumericValue(Arrays.copyOfRange(arr, 0, arr.length-1));

        if(currentValue == -1)
            return (double)-1;

        return currentValue * soldValue.get(arr[arr.length-1]);
    }

    /**
     * a utils method to generate Roman string from Alien input
     * @param arr
     * @return
     */
    private String generateRomanFromGalacticUnit(String[] arr){
        StringBuilder romanNumeral = new StringBuilder();
        int i;
        for(i = 0; i< arr.length; i++){
            Roman roman = romanMap.get(arr[i]);
            if(roman != null){
                romanNumeral.append(roman.getDisplay());
            }
            else
                break;
        }

        if(i != arr.length)
            return null;

        return romanNumeral.toString();
    }


}
