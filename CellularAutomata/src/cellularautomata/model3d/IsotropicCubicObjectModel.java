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
package cellularautomata.model3d;

public class IsotropicCubicObjectModel<AsymmetricSection_Type extends IsotropicCubicObjectModelAsymmetricSection<Object_Type>, Object_Type> extends IsotropicCubicModel<AsymmetricSection_Type> implements ObjectModel3D<Object_Type> {
	
	public IsotropicCubicObjectModel(AsymmetricSection_Type asymmetricSection) {
		super(asymmetricSection);
	}

	@Override
	public Object_Type getFromPosition(int x, int y, int z) throws Exception {	
		int centerX = asymmetricSection.getMinX();
		int centerY = asymmetricSection.getMinY();
		int centerZ = asymmetricSection.getMinZ();
		x -= centerX;
		y -= centerY;
		z -= centerZ;
		if (x < 0) x = -x;
		if (y < 0) y = -y;
		if (z < 0) z = -z;
		if (x >= y) {
			if (y < z) {
				if (x >= z) { 
					//x >= z > y
					int swp = y;
					y = z;
					z = swp;
				} else {
					//z > x >= y
					int swp = y;
					y = x;
					x = z;
					z = swp;
				}
			}
		} else if (y >= z) {
			if (x >= z) {
				//y > x >= z
				int swp = x;
				x = y;
				y = swp;
			} else {
				//y >= z > x
				int swp = x;
				x = y;
				y = z;
				z = swp;
			}
		} else {
			// z > y > x
			int swp = x;
			x = z;
			z = swp;
		}
		x += centerX;
		y += centerY;
		z += centerZ;
		return asymmetricSection.getFromPosition(x, y, z);
	}

}
