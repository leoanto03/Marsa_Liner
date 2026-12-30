<%@ taglib prefix="security"
 uri="http://www.springframework.org/security/tags"%>
<style>
   .handsontable table thead th{
        background-color: #42a5f5;
    }
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="wrapper-md">
   <div class="panel panel-default panel-default-form">
    <%@include file="/views/layout/panel-header-form.jsp"%>
    <div class="panel-body">
     <form name="summaryObjensesForm" class="form-horizontal">
             <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
          <div style="height:290px; overflow: scroll; width: 100% ;overflow-x: hidden;overflow-y: hidden;">
       <div id="timelinehandson" class="handsontable"></div>
      </div>
     </div>
           <div class="form-actions">
       <div class="row">
        <div class="col-md-12 ">  
          <button class="btn btn-success" type="button"
           ng-click="save()">
         Save
          </button>
        </div>
       </div>
      </div>
     </div> 
            </form>
      </div>
      
      <br>
    </div>
    </div>
    </div>
    </div>
    