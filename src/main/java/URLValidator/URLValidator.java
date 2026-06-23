package URLValidator;

public class URLValidator {
    public boolean isValid(String url){
        if(!url.startsWith("http://") && !url.startsWith("https://")){
            return false;
        }
        int countStart = 0;
        if(url.startsWith("http://")){
            countStart = 7;
        }
        else{
            countStart = 8;
        }
        return url.substring(countStart).contains(".");
    }
    public static void main(String[] args) {
        URLValidator validator = new URLValidator();

        System.out.println(validator.isValid("https://google.com"));
        System.out.println(validator.isValid("http://facebook.com"));
        System.out.println(validator.isValid("google.com"));
    }
}
