package gui;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import business.Volkshochschulkurs;
import business.VolkshochschulkursModel;
import javafx.stage.Stage;

public class VolkshochschulkursControl {

	
	private VolkshochschulkursModel volkshochschulkursModel;
	private VolkshochschulkursView volkshochschulkursView;
	public VolkshochschulkursControl(Stage primaryStage) {
		super();
		this.volkshochschulkursModel = new VolkshochschulkursModel();
		this.volkshochschulkursView = new VolkshochschulkursView(this, volkshochschulkursModel, primaryStage);
	}
	
	public void nehmeVolkshochschulkursAuf(){
	 	try{
	 		this.volkshochschulkursModel.setVolkshochschulkurs( new Volkshochschulkurs(
	 				volkshochschulkursView.getTxtKursname().getText(), 
		            Float.parseFloat(volkshochschulkursView.getTxtKursbeitrag().getText()),
		            volkshochschulkursView.getTxtWochentag().getText(),
		            volkshochschulkursView.getTxtStartuhrzeit().getText(),
		            volkshochschulkursView.getTxtStandvorkenntnisse().getText().split(";")));
	 		volkshochschulkursView.zeigeInformationsfensterAn("Die Volkshochschule wurde aufgenommen!");
	    	}
	    	catch(Exception exc){
	    		volkshochschulkursView.zeigeFehlermeldungsfensterAn(exc.getMessage());
	  	}
	 }
	
	
	public void schreibeVolkshochschulkursenInCsvDatei() {
		try {
			volkshochschulkursModel.schreibeVolkshochschulkursenInCsvDatei();
			volkshochschulkursView.zeigeInformationsfensterAn(
	   			"Die Volkshochschulkursen wurden gespeichert!");
		}	
		catch(IOException exc){
			volkshochschulkursView.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			volkshochschulkursView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}
	
	
	public void leseAusDatei(String typ){
	 	try {
	 		volkshochschulkursModel.leseAusDatei(typ);
			}
			catch(IOException exc){
				volkshochschulkursView.zeigeFehlermeldungsfensterAn(
					"IOException beim Lesen!");
			}
			catch(Exception exc){
				volkshochschulkursView.zeigeFehlermeldungsfensterAn(
					"Unbekannter Fehler beim Lesen!");
			}
		}
	
	
	
	
	
	
}
