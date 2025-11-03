public class List <Item> {

    private Item [] arr;
    int count;

     public List(int size){

        arr = (Item[]) new Object[size];
        count = 0 ;
    }

    public Item get (int index){

         return arr[index];
    }

    public void set (int index , Item item){

         arr[index] = item;
    }

    public boolean Is_Full(){

         if (count == arr.length)
             return true;
         return false;
    }

    void AddLast(Item item){

        if (Is_Full()){
            System.out.println("Array is full Can't add more items !!");
            return;
        }
        else{
            arr[count] = item;
            count++;
        }}

        void Display(){

            for ( int i =0 ; i < count ; i++){
                System.out.println(arr[i]);
            }
        }

        boolean Search(Item item){
            for ( int i =0 ; i < count ; i++){
                if ( item == arr[i]){
                    System.out.println("Your search is found at " + i);
                    return true;
                }
            }
            return false;

        }

        Item [] reverse(){
         Item [] result = (Item[]) new Object [arr.length];
         for (int i = 0 ; i < count  ; i++) {
         result[i] = arr[count-i-1];
         }
         return result;
        }

        void Insert(int index , Item new_item){

         if (Is_Full()){
             System.out.println("Array is full ");
             return;
         }
         else {
             for ( int i = count ; i > index ; i--){
                 arr[i] = arr[i-1];
             }
             arr[index] = new_item;

         }
        }

        void delete (int index){
         for (int i = index ; i < count-1 ; i++){
             arr[i] = arr [i+1];
         }
        }

        Item [] Enlarge(int new_size){
         if (new_size <= arr.length)
             return arr;
         else {
             Item [] enlarged = (Item[]) new Object [new_size];
             for(int i = 0 ; i < count ; i++ ){
                 enlarged[i] = arr[i];
             }
             return enlarged;
         }
        }
    }

