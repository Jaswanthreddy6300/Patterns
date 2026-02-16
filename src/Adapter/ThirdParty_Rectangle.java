package Adapter;

public class ThirdParty_Rectangle implements Shape{
	RectangleLegacy rl;
	
	ThirdParty_Rectangle(RectangleLegacy rl){
		this.rl=rl;
	}

	@Override
	public void draw() {
		rl.draw();
	}
	
	
}
