package org.okcoder.fw.domain.entity;

import java.time.LocalDateTime;

public abstract class AbstractEntity {

	private int currendRecordCount;
	
    private LocalDateTime createTime;

    private LocalDateTime updateTime;

	public LocalDateTime getCreateTime() {
		return createTime;
	}

	public void setCreateTime(LocalDateTime createTime) {
		this.createTime = createTime;
	}

	public LocalDateTime getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(LocalDateTime updateTime) {
		this.updateTime = updateTime;
	}

	public int getCurrendRecordCount() {
		return currendRecordCount;
	}

	public void setCurrendRecordCount(int currendRecordCount) {
		this.currendRecordCount = currendRecordCount;
	}

}
