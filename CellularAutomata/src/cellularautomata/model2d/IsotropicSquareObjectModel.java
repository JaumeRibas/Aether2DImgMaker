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
package cellularautomata.model2d;

public class IsotropicSquareObjectModel<AsymmetricSection_Type extends IsotropicSquareObjectModelAsymmetricSection<Object_Type>, Object_Type> 
	extends IsotropicSquareModel<AsymmetricSection_Type> implements ObjectModel2D<Object_Type> {
	
	public IsotropicSquareObjectModel(AsymmetricSection_Type asymmetricSection) {
		super(asymmetricSection);
	}

	@Override
	public Object_Type getFromPosition(int x, int y) throws Exception {	
		int centerX = asymmetricSection.getMinX();
		int centerY = asymmetricSection.getMinY();
		x -= centerX;
		y -= centerY;
		if (x < 0) x = -x;
		if (y < 0) y = -y;
		if (y > x) {
			int swp = x;
			x = y;
			y = swp;
		}
		x += centerX;
		y += centerY;
		return asymmetricSection.getFromPosition(x, y);
	}

}
