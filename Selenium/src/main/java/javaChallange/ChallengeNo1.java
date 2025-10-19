package javaChallange;

public class ChallengeNo1 {

	public static void main(String[] args) {

		String str;
//		str ="Hello World";
//		str =" fly me   to   the moon  ";
		str = "luffy is still joyboy";
		System.out.println("The last word with length : " + (ChallengeNo1(str)));
//		System.out.println(ChallengeNo1(str));

	}

	static int ChallengeNo1(String s) {
		String str = s.trim();
		int count = 0;

		for (int i = str.length() - 1; i >= 0; i--) {

			if (str.charAt(i) != ' ') {
				count++;
			} else {
				break;
			}
		}
		return count;
	}

}
