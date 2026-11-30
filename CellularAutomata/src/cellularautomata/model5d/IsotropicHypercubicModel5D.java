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

import cellularautomata.model.IsotropicHypercubicModel;

public class IsotropicHypercubicModel5D<AsymmetricSection_Type extends IsotropicHypercubicModelAsymmetricSection5D> extends IsotropicHypercubicModel<AsymmetricSection_Type> implements Model5D {
	
	public IsotropicHypercubicModel5D(AsymmetricSection_Type asymmetricSection) {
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
	public int getMinV() { return asymmetricSection.getMinV() - asymmetricSection.getSize() + 1; }

	@Override
	public int getMaxV() { return asymmetricSection.getMaxV(); }

	@Override
	public int getMinW() { return asymmetricSection.getMinW() - asymmetricSection.getSize() + 1; }

	@Override
	public int getMaxW() { return asymmetricSection.getMaxW(); }

	@Override
	public int getMinX() { return asymmetricSection.getMinX() - asymmetricSection.getSize() + 1; }

	@Override
	public int getMaxX() { return asymmetricSection.getMaxX(); }

	@Override
	public int getMinY() { return asymmetricSection.getMinY() - asymmetricSection.getSize() + 1; }

	@Override
	public int getMaxY() { return asymmetricSection.getMaxY(); }

	@Override
	public int getMinZ() { return asymmetricSection.getMinZ() - asymmetricSection.getSize() + 1; }

	@Override
	public int getMaxZ() { return asymmetricSection.getMaxZ(); }

}
