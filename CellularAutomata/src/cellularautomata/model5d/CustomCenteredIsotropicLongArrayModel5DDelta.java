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

import cellularautomata.numbers.BigInt;

public class CustomCenteredIsotropicLongArrayModel5DDelta implements CenteredIsotropicHypercubicNumericModelAsymmetricSection5D<BigInt> {	

	private final CenteredIsotropicHypercubicLongArrayModelAsymmetricSection5D model;
	private long[][][][][] oldGrid;
	private int size;

	public CustomCenteredIsotropicLongArrayModel5DDelta(CenteredIsotropicHypercubicLongArrayModelAsymmetricSection5D model) throws Exception {
		this.model = model;
		nextStep();
	}
	
	@Override
	public Boolean nextStep() throws Exception {
		oldGrid = null;
		oldGrid = model.grid.clone();//Clone it because it gets progressively cleared
		int oldSize = model.getMaxCoordinate();
		Boolean result = model.nextStep();
		int newSize = model.getMaxCoordinate();
		size = Math.min(oldSize, newSize);
		return result;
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
		return size;
	}

	@Override
	public BigInt getFromPosition(int v, int w, int x, int y, int z) {
		return BigInt.valueOf(model.grid[v][w][x][y][z]).subtract(BigInt.valueOf(oldGrid[v][w][x][y][z]));
	}

	@Override
	public String getName() {
		return model.getName();
	}
	
	@Override
	public String getWholeIsotropicModelSubfolderPath() {
		return model.getWholeIsotropicModelSubfolderPath() + "/delta";
	}

	@Override
	public void backUp(String backupPath, String backupName) throws Exception {
		model.backUp(backupPath, backupName);
	}
	
}
