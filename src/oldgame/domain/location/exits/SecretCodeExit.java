package oldgame.domain.location.exits;

import oldgame.domain.location.Location;
import oldgame.domain.location.Direction;
import java.util.Scanner;
import oldgame.domain.util.GameLog;
public class SecretCodeExit extends Exit{

	private final int SECRETCODE ;

	public SecretCodeExit(Direction newExit ,Location dest, int code) {
		super(newExit , dest);
		this.SECRETCODE = code;
	}

	@Override
	public boolean open() {
		boolean res = false;
        if (this.getIsLocked()==true) {
            GameLog.log("The door is locked. You must unlock it first!");
        }else {
        	this.setOpen(true);
        	GameLog.log("the door is open!");
        	res = true;
        }
        return res;
    }
	
	@Override
	public boolean unlock(){
		
		boolean res = false;
		 Scanner sc = new Scanner(System.in);
		 System.out.print("This door requires a secret code. Enter the code: "); 
		 String input = sc.nextLine();

		//on va pas faire une verif si le text ecrit par l utilisateur est bien des nombres ou non 
		int code = Integer.parseInt(input);
		if(code == SECRETCODE){
			this.setLocked(false);
			GameLog.log("The door opens successfully!");
			res = true;
		}
		else{
			GameLog.log("Wrong code! You can’t pass. try again!");
		}
		return res;
	}

	 public boolean checkCode(int code) {
	        return this.SECRETCODE == code;
	    }
	 public int getSECRETCODE() {
	        return this.SECRETCODE;
	    }

	@Override
	public boolean needsCode() {
		return this.getIsLocked();
	}
}
