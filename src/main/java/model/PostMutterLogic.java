package model;

import java.util.List;


public class PostMutterLogic {
	public void execute(Mutter mutter, List<Mutter> mutterList) {
		mutter.setId(MutterFileManager.generateId());
		mutterList.add(0,mutter);
		MutterFileManager.saveMutters(mutterList);
	}
}
