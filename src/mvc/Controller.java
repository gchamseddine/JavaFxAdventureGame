package mvc;

import java.util.ArrayList;
import java.util.List;

public abstract class Controller {

	/// Sub-controllers		
	protected final List<Controller> subControllers = new ArrayList<>();
		
	/// Related [Model]
	protected final Model model;

	/// Related [View]
	protected final View view;

	protected Controller(Model p_model, View p_view){
		this.model = p_model;
		this.view = p_view;	
	}
	
	/// {@return the related [Model]}
	public Model getModel(){
		return this.model;
	}
	
	/// {@return the related [View]}
	public View getView(){
		return this.view;	
	}
	
}