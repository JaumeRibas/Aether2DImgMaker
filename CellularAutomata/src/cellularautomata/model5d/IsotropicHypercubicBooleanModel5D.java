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

public class IsotropicHypercubicBooleanModel5D extends IsotropicHypercubicModel5D<IsotropicHypercubicBooleanModelAsymmetricSection5D> implements BooleanModel5D {
	
	public IsotropicHypercubicBooleanModel5D(IsotropicHypercubicBooleanModelAsymmetricSection5D asymmetricSection) {
		super(asymmetricSection);
	}
	
	@Override
	public boolean getFromPosition(int v, int w, int x, int y, int z) throws Exception {
		int centerV = asymmetricSection.getMinV();
		int centerW = asymmetricSection.getMinW();
		int centerX = asymmetricSection.getMinX();
		int centerY = asymmetricSection.getMinY();
		int centerZ = asymmetricSection.getMinZ();
		v -= centerV;
		w -= centerW;
		x -= centerX;
		y -= centerY;
		z -= centerZ;
		if (v < 0) v = -v;
		if (w < 0) w = -w;
		if (x < 0) x = -x;
		if (y < 0) y = -y;
		if (z < 0) z = -z;
		//sort coordinates
		//TODO faster sorting?
		boolean sorted;
		do {
			sorted = true;
			if (z > y) {
				sorted = false;
				int swp = z;
				z = y;
				y = swp;
			}
			if (y > x) {
				sorted = false;
				int swp = y;
				y = x;
				x = swp;
			}
			if (x > w) {
				sorted = false;
				int swp = x;
				x = w;
				w = swp;
			}
			if (w > v) {
				sorted = false;
				int swp = w;
				w = v;
				v = swp;
			}
		} while (!sorted);
		v += centerV;
		w += centerW;
		x += centerX;
		y += centerY;
		z += centerZ;
		return asymmetricSection.getFromPosition(v, w, x, y, z);
	}

}
