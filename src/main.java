public class main {

    static void findDuplicate(Object[] data) {
        Object [] duplicateElements = new Object[data.length];
        for (int i=0;i<data.length;i++){
            for (int j=i+1; j<data.length; j++){
                if(data[i].equals(data[j])){
                    duplicateElements[i] = data[i];
                }
            }
        }
        for(Object duplicate : duplicateElements){
            if (duplicate != null) {
                System.out.println(duplicate);
            }
        }

    }
    public static void main(String[] args) {
        Object[] ages = {12,12,34,34,"Endy","Endy",52};
        findDuplicate(ages);

    }
}
