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
package cellularautomata.model5d;

import cellularautomata.model.CenteredIsotropicHypercubicModel;

public class CenteredIsotropicHypercubicModel5D<AsymmetricSection_Type extends CenteredIsotropicHypercubicModelAsymmetricSection5D> extends CenteredIsotropicHypercubicModel<AsymmetricSection_Type> implements Model5D {
	
	public CenteredIsotropicHypercubicModel5D(AsymmetricSection_Type asymmetricSection) {
		super(asymmetricSection);
	}
	
	@Override
	public String getVLabel() {
		return asymmetricSection.getVLabel();
	}
	
	@Override
	public String getWLabel() {
		return asymmetricSection.getWLabel();
	}
	
	@Override
	public String getXLabel() {
		return asymmetricSection.getXLabel();
	}
	
	@Override
	public String getYLabel() {
		return asymmetricSection.getYLabel();
	}
	
	@Override
	public String getZLabel() {
		return asymmetricSection.getZLabel();
	}

	@Override
	public int getMinV() { return -asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMaxV() { return asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMinW() { return -asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMaxW() { return asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMinX() { return -asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMaxX() { return asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMinY() { return -asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMaxY() { return asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMinZ() { return -asymmetricSection.getMaxCoordinate(); }

	@Override
	public int getMaxZ() { return asymmetricSection.getMaxCoordinate(); }

}
