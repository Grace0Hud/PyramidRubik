package model;

public enum Color4
{
    Yellow,Red,Green,Blue;

    public String shortName()
    {
	  return switch (this)
	  {
		case Red -> "R";
		case Blue -> "B";
		case Yellow -> "Y";
		case Green -> "G";
	  };
    }
}
