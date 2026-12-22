package com.my.column.common;

import com.my.column.entity.ArticleEntity;
import com.my.column.entity.ColumnEntity;
import com.my.column.entity.UserEntity;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EntityAndCommonCharacterizationTest {

    @Test
    void serviceResultEnum() {
        assertThat(ServiceResultEnum.SUCCESS.getResult()).isEqualTo("success");
        assertThat(ServiceResultEnum.ERROR.getResult()).isEqualTo("error");
        assertThat(ServiceResultEnum.DB_ERROR.getResult()).isEqualTo("database error");
        assertThat(ServiceResultEnum.LOGIN_ERROR.getResult()).isEqualTo("登录失败！");
        assertThat(ServiceResultEnum.valueOf("DATA_NOT_EXIST")).isSameAs(ServiceResultEnum.DATA_NOT_EXIST);
        assertThat(ServiceResultEnum.values()).hasSize(12);
    }

    @Test
    void constants() {
        assertThat(Constants.USER_SESSION_KEY).isEqualTo("myColumnUser");
        assertThat(Constants.VERIFY_CODE_KEY).isEqualTo("userVerifyCode");
        assertThat(Constants.Column_PAGE_LIMIT).isEqualTo(5);
        assertThat(Constants.FILE_UPLOAD_DIC).isEqualTo("D:\\upload\\");
    }

    @Test
    void userEntity() {
        UserEntity u = new UserEntity();
        u.setUserId(1L);
        u.setLoginName("n");
        u.setPasswordMd5("p");
        u.setHeadImgUrl("h");
        u.setIntroduce("i");
        u.setProfession("pr");
        u.setAddress("a");
        assertThat(u.getUserId()).isEqualTo(1L);
        assertThat(u.getLoginName()).isEqualTo("n");
        assertThat(u.getPasswordMd5()).isEqualTo("p");
        assertThat(u.getHeadImgUrl()).isEqualTo("h");
        assertThat(u.getIntroduce()).isEqualTo("i");
        assertThat(u.getProfession()).isEqualTo("pr");
        assertThat(u.getAddress()).isEqualTo("a");
        assertThat(u.getCreateTime()).isNull();
        assertThat(u.toString()).startsWith("UserEntity [Hash = ")
                .contains(", userId=1, loginName=n, passwordMd5=p, headImgUrl=h, introduce=i, profession=pr, address=a, createTime=null]");
    }

    @Test
    void columnEntity() {
        ColumnEntity c = new ColumnEntity();
        assertThat(c.getColumnId()).isNull();
        c.setColumnId(2L);
        c.setUserId(1L);
        c.setColumnName("cn");
        c.setColumnCover("cc");
        c.setColumnIntroduce("ci");
        assertThat(c.getColumnId()).isEqualTo(2L);
        assertThat(c.getUserId()).isEqualTo(1L);
        assertThat(c.getColumnName()).isEqualTo("cn");
        assertThat(c.getColumnCover()).isEqualTo("cc");
        assertThat(c.getColumnIntroduce()).isEqualTo("ci");
        assertThat(c.toString()).startsWith("ColumnEntity [Hash = ").contains("columnId=2").contains("columnName=cn");
    }

    @Test
    void articleEntity() {
        ArticleEntity a = new ArticleEntity();
        a.setArticleId(3L);
        a.setColumnId(2L);
        a.setArticleTitle("t");
        a.setArticleContent("c");
        assertThat(a.getArticleId()).isEqualTo(3L);
        assertThat(a.getColumnId()).isEqualTo(2L);
        assertThat(a.getArticleTitle()).isEqualTo("t");
        assertThat(a.getArticleContent()).isEqualTo("c");
        assertThat(a.toString()).startsWith("ArticleEntity [Hash = ").contains("articleId=3");
    }
}
