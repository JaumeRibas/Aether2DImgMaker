/* Aether2DImgMaker -- console app to generate images of the Aether cellular automaton in 2D
    Copyright (C) 2017-2026 Jaume Ribas

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <http://www.gnu.org/licenses/>
 */
package cellularautomata.model5d;

public class CustomCenteredIsotropicBooleanArrayModel5D2StepsDelta implements CenteredIsotropicHypercubicBooleanModelAsymmetricSection5D {	

	private final CenteredIsotropicHypercubicBooleanArrayModelAsymmetricSection5D model;
	private boolean[][][][][] previousStepGrid;
	private boolean[][][][][] stepBeforePreviousGrid;
	private int previousStepSize;
	private int stepBeforePreviousSize;

	public CustomCenteredIsotropicBooleanArrayModel5D2StepsDelta(CenteredIsotropicHypercubicBooleanArrayModelAsymmetricSection5D model) throws Exception {
		this.model = model;
		stepBeforePreviousGrid = model.grid/*.clone()*/;//No need to clone it because it's used with the toppling alternation compliance class
		stepBeforePreviousSize = model.getMaxCoordinate();
		model.nextStep();
		previousStepGrid = model.grid/*.clone()*/;
		previousStepSize = model.getMaxCoordinate();
		model.nextStep();
	}
	
	@Override
	public Boolean nextStep() throws Exception {
		stepBeforePreviousGrid = previousStepGrid;
		stepBeforePreviousSize = previousStepSize;
		previousStepGrid = model.grid/*.clone()*/;
		previousStepSize = model.getMaxCoordinate();
		return model.nextStep();
	}

	@Override
	public Boolean isChanged() {
		return model.isChanged();
	}

	@Override
	public long getStep() {
		return model.getStep();
	}

	@Override
	public int getMaxCoordinate() {
		return Math.min(model.getMaxCoordinate(), stepBeforePreviousSize);
	}

	@Override
	public boolean getFromPosition(int v, int w, int x, int y, int z) {
		return model.grid[v][w][x][y][z] != stepBeforePreviousGrid[v][w][x][y][z];
	}

	@Override
	public String getName() {
		return model.getName();
	}
	
	@Override
	public String getWholeIsotropicModelSubfolderPath() {
		return model.getWholeIsotropicModelSubfolderPath() + "/two_steps_delta";
	}

	@Override
	public void backUp(String backupPath, String backupName) throws Exception {
		model.backUp(backupPath, backupName);
	}
	
}
