public class Main {
    public static void main(String[] args) {
        double[] pace = {70.0, 75.0, 80.0, 85.0, 90.0, 95.0};
        double[] overallRatings = {72.0, 76.0, 81.0, 84.0, 89.0, 93.0};
        double weight = 0.0;
        double learningRate = 0.0001;
    
    
    // The final training loop will go here!
    for (int i = 0; i < 10; i++) {
        weight = weight - (learningRate * calculateGradient(pace, overallRatings, weight));
        System.out.println("Weight: " + weight);
        System.out.println("Error: " + calculateError(pace, overallRatings, weight));

    }
    
    for (int i = 0; i < pace.length; i++) {
            System.out.println("Prediction: " + pace[i] * weight  + ", Overall Rating: " + overallRatings[i]);
        }
    System.out.println("Final Weight: " + weight);
}


    public static double calculateError(double[] pace, double[] overallRatings, double weight) {
        //mean Squared Error
        double totalError = 0.0;
        double error = 0.0;
        for (int i = 0; i < overallRatings.length; i++) {
            // calculate the error
            error = ((pace[i] * weight) - overallRatings[i]);
            //sqaure it
            totalError += error * error;
        }
        // divide it by 6 (amount of players)
        totalError = totalError / overallRatings.length;
        return totalError;
    }
            
        
        
    public static double calculateGradient(double[] pace, double[] overallRatings, double weight) {
        double playerGradient = 0.0;
    
        for (int i = 0; i < overallRatings.length; i++) {
                        //(((prediction)         Raw Mistake)         change amount)             
            playerGradient += ((pace[i] *  weight) - overallRatings[i]) * pace[i];
        }
        return playerGradient / overallRatings.length;
    }
}
    

