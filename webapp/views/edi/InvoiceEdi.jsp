<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 		<%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel panel-default panel-default-form">
  <!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
   
    <li>
     <a>EDI</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Invoice EDI</a>
    </li>
   </ol> -->
  </div>
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(contInvoice)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Invoice Number</label>
        <div class="col-md-5">
         <div id="invoice" class="selectivity-input example-input selectivity-slot vessel_sel"></div>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
       <security:authorize access="hasRole('${form_code}_${add}')">
       <button class="btn btn-success" type="submit" tooltip="Search" ng-click="submit()">
        Generate EDI FILE
       </button>
       </security:authorize>
       <button class="btn btn-info" type="reset" class="btn btn-success" tooltip="Reset">
        <i class="fa fa-undo"></i>
        Reset
       </button>
      
       <a id="tbPdfExport" stype="display:none" href="filePath/{{invoice}}.txt" download="{{invoice}}.txt"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>

