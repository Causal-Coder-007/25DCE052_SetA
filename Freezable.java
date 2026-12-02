interface Freezable{
    final int MAX_FREEZE_DAYS = 30;
    

    default void freeze(int days) throws FreezeLimitException{
        
        if(MAX_FREEZE_DAYS - days > days){
            System.out.println("frozen "+days+" day(s)");
        }
        else{
            
            throw new FreezeLimitException("Freeze limit exceeded: only "+(MAX_FREEZE_DAYS - days)+"day(s) left");
            
        }
    
    
    }


    default int getFrozenDays(){
        return MAX_FREEZE_DAYS ;
    }
}

class FreezeLimitException extends Exception{
    FreezeLimitException(String message){
        super(message);
    }
}
