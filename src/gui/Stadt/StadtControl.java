package gui.Stadt;

import business.StadtfuehrungModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class StadtControl implements Observer {

	private StadtfuehrungModel stadtfuehrungModel;
	private StadtView stadtView;

	public StadtControl(Stage PrimaryStage) {
		this.stadtfuehrungModel = stadtfuehrungModel.getInstanc();
		this.stadtView = new StadtView(stadtfuehrungModel, this, PrimaryStage);

		stadtfuehrungModel.addObserver(this);
	}

	public void update() {
		// TODO Auto-generated method stub

		stadtView.zeigeStadtfuehrungenAn();

	}

}
