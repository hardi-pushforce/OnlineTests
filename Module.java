public class Module {
    private String code;
    private String name;
    private int contactHours;
    
    public Module(String _code, String _name, int _contactHours){
        code=_code;
        name=_name;
        contactHours=_contactHours;
    }
    public void setName(String _name){
        name=_name;
    }
    public void setContactHours(int _contactHours){
        conactHours = _contactHours;
    }
    
    public String getName(){
        return name;
    }
    public String getCode(){
        return code;
    }
    public int getContactHours(){
        return contactHours;
    }

}
