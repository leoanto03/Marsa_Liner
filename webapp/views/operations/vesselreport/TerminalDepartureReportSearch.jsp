<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md" ng-init="getDropdownvalue()">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="finalloadingSummaryList">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">

      <div class="col-sm-6 col-md-6 col-lg-6">
       <fieldset>
        <div class="form-group">
         <label class="col-md-4 control-label">Vessel</label>
         <div class="col-md-8">
          <selectivity list="vesselist" property="vessel" name="vessel"
           object="finalloadingSummarylist.vessel"></selectivity>
         </div>
        </div>
        <div class="form-group">
         <label class="col-md-4 control-label">POL</label>
         <div class="col-md-8">
          <selectivity list="voyagePolList"
           property="finalloadingSummarylist.pol" name="pol"></selectivity>
         </div>
        </div>
  
       
       
       </fieldset>
      </div>


      <div class="col-sm-6 col-md-6 col-lg-6">
       <fieldset>
        <div class="form-group">
         <label class="col-md-4 control-label">Voyage</label>
         <div class="col-md-8">
          <selectivity list="voyageList"
           property="finalloadingSummarylist.voyage" name="voyage"
           object="voyage"></selectivity>
         </div>

        </div>
        <div class="form-group">
         <label class="col-md-4 control-label">POD</label>
         <div class="col-md-8">
          <selectivity list="voyagePodList"
           property="finalloadingSummarylist.pod" name="pod"></selectivity>
         </div>
        </div>
   
      
        
       </fieldset>
      </div>

     </div>
    </div>
    <div data-ng-if="messageHeaderList.length > 0">
     <div>
      <header id="btntoggle" data-role="heading"
       class="btn btn-default col-sm-12 col-md-12 col-lg-12"
       data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Report Header</a>
       </div>
      </header>
      <div data-role="content" class="form-horizontal"
       data-collapse="isCollapsed">
       <ul class="dragList row list-unstyled">
        <li data-ng-repeat="column in messageHeaderList"
         class="col-sm-3 col-md-3 col-lg-3">
         <div class="row" data-ng-drag="column.isDraggable"
          data-ng-drop="column.isDraggable"
          data-ng-drop-success="onDropComplete($index, $data,$event)"
          data-ng-drag-data="column" style="width: 100%">
          <label class="control-label col-md-8">{{column.title}}
           :</label>
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox"> <input
            type="checkbox" data-ng-model="column.visible"
            data-ng-disabled="column.isDefault" /> <i></i>
           </label>
          </div>
         </div>
        </li>
        <li class="col-md-3 col-sm-3 col-lg-3 last-child"
         data-ng-drop="true"
         data-ng-drop-success="onDropComplete($index, $data,$event)">
         <div class="row">
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox"> </label>
          </div>
         </div>
        </li>
       </ul>
      </div>
     </div>
    </div>


    <div class="form-actions" data-ng-if="!isSubmit">
     <div class="row">
      <%-- <div class="col-md-12">
        <security:authorize access="hasRole('${form_code}_${add}')">
       <button class="btn btn-success" type="button" tooltip="ADD"
        style="background-color: #ec694a; border-color: #ec694a;"
        data-ng-click="doSubmit(finalloadingSummarylist,'clickView')">
        <i class="fa">Submit</i>
       </button>
       </security:authorize>
      </div> --%>
      
      <div class="col-md-12">
        <security:authorize access="hasRole('${form_code}_${add}')">
       <button class="btn btn-success" type="button" tooltip="ADD"
        data-ng-click="doSubmit(finalloadingSummarylist,'clickView')">
        <i class="fa"></i>Submit
       </button>
       </security:authorize>
      </div>
     </div>
    </div>
    <div class="form-actions" data-ng-if="isSubmit">
     <div class="row">
      <div class="col-md-12">
        <security:authorize access="hasRole('${form_code}_${view}')">
       <button class="btn btn-success" type="button"
        data-ng-click="doSubmit(finalloadingSummarylist,'submitView')">
        <i class="fa"></i>View
       </button>
       </security:authorize>
       <button class="btn btn-danger" type="button"
        data-ng-click="cancel()">
        <i class="fa"></i>Cancel
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
  <div class="form-group">
<h4 class="padding-left-10">{{errorName}}</h4>
  </div>
</div>
</div>
<div class="modal-footer">
 <button class="btn btn-danger" ng-click="closeErrorDialog()">Close</button>
</div>
</div>
</div>
</script>
