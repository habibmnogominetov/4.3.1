public class Cadet {
    private int _id;
    private String _name;
    private String _lastName;
    private SpecialType _speciality;

    public Cadet() {
    }

    public Cadet(int _id, String _name, String _lastName, SpecialType _speciality) {
        this._id = _id;
        this._name = _name;
        this._lastName = _lastName;
        this._speciality = _speciality;
    }

    public int getId() {
        return _id;
    }

    public void setId(int _id) {
        this._id = _id;
    }

    public String getName() {
        return _name;
    }

    public void setName(String _name) {
        this._name = _name;
    }

    public String getLastName() {
        return _lastName;
    }

    public void setLastName(String _lastName) {
        this._lastName = _lastName;
    }

    public SpecialType getSpeciality() {
        return _speciality;
    }

    public void setSpeciality(SpecialType _speciality) {
        this._speciality = _speciality;
    }



    public static Cadet of(int id, String name, String lastName, SpecialType type) throws InstantiationException {
        if(id>= 0 && id <= 31){
            return new Cadet (id,name,lastName,type);
        } else {
            throw new InstantiationException("Invalid id: "+id);
        }
    }

    @Override
    public String toString() {
        return "Cadet (" +
                "id - " + _id +
                ", Name='" + _name + '\'' +
                ", LastName='" + _lastName + '\'' +
                ", Speciality=" + _speciality +
                ')';
    }
}
