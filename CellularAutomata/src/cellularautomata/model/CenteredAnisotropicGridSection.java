/* Aether2DImgMaker -- console app to generate images of the Aether cellular automaton in 2D
    Copyright (C) 2017-2025 Jaume Ribas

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
package cellularautomata.model;

/**
 * An asymmetric section of an isotropic hypercubic region of a grid with center at the origin of coordinates.
 * The asymmetric section is the one within the region where x1 >= x2 >= x3 ... >= xN >= 0.
 *  
 * @author Jaume
 *
 */
public class CenteredAnisotropicGridSection implements CenteredIsotropicHypercubicModelAsymmetricSection {
	
	protected final int dimension;
	protected final int maxCoordinate;

	public CenteredAnisotropicGridSection(int dimension, int hypercubeSide) {
		if (dimension < 0) {
			throw new IllegalArgumentException("The dimension must be greater than zero.");
		}
		if (hypercubeSide < 1) {
			throw new IllegalArgumentException("The hypercube's side must be greater than zero.");
		}
		if (hypercubeSide%2 == 0) {
			throw new IllegalArgumentException("The hypercube's side must be odd.");
		}
		this.dimension = dimension;
		this.maxCoordinate = hypercubeSide/2;
	}

	@Override
	public int getGridDimension() {
		return dimension;
	}

	@Override
	public int getMaxCoordinate() {
		return maxCoordinate;
	}

	@Override
	public Boolean nextStep() throws Exception {
		throw new UnsupportedOperationException();
	}

	@Override
	public Boolean isChanged() {
		throw new UnsupportedOperationException();
	}

	@Override
	public long getStep() {
		throw new UnsupportedOperationException();
	}

	@Override
	public String getName() {
		throw new UnsupportedOperationException();
	}

	@Override
	public String getWholeIsotropicModelSubfolderPath() {
		throw new UnsupportedOperationException();
	}

	@Override
	public void backUp(String backupPath, String backupName) throws Exception {
		throw new UnsupportedOperationException();
	}

}
