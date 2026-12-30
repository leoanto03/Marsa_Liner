<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
 <input type="hidden" value="${form_code}" id="form_code_id">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
       <div class="form-group">
        <label class="col-md-5 control-label"> From Vessel</label>
        <div class="col-md-7">
            <selectivity list="fromvesselList" property="book.fromvessel" id="fromvessel_id" ng-model="book.fromvessel"></selectivity>
        </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-5 control-label"> From Voyage</label>
        <div class="col-md-7">
            <selectivity list="fromvoyageList" property="book.fromvoyage" id="fromvoyage_id" ng-model="book.fromvoyage"></selectivity>
        </div>
       </div>
       
          <div class="col-sm-12 col-md-4 col-lg-4">
            <div class="form-group">
        <label class="col-md-5 control-label"> POL</label>
        <div class="col-md-7">
            <selectivity list="fromPortList" property="book.fromPol" id="fromPol_id" ng-model="book.fromPol"></selectivity>
        </div>
       </div>
          </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
              <div class="form-group">
        <label class="col-md-5 control-label"> POD</label>
        <div class="col-md-7">
            <selectivity list="fromPortList" property="book.fromPod" id="fromPod_id" ng-model="book.fromPod"></selectivity>
        </div>
       </div>
          </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
               <div class="form-group">
        <label class="col-md-5 control-label"> FPOD</label>
        <div class="col-md-7">
            <selectivity list="fromPortList" property="book.fromFpod" id="fromfpod_id" ng-model="book.fromFpod"></selectivity>
        </div>
       </div>
          </div>
       
     </div>
    
    
    <div class="col-sm-12 col-md-6 col-lg-6">
       <div class="form-group">
        <label class="col-md-5 control-label"> To Vessel</label>
        <div class="col-md-7">
            <selectivity list="tovesselList" property="book.tovessel" id="tovessel_id" ng-model="book.tovessel"></selectivity>
        </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-5 control-label"> To Voyage</label>
        <div class="col-md-7">
            <selectivity list="tovoyageList" property="book.tovoyage" id="tovoyage_id" ng-model="book.tovoyage"></selectivity>
        </div>
       </div>
       
          <div class="col-sm-12 col-md-4 col-lg-4">
            <div class="form-group">
        <label class="col-md-5 control-label"> POL</label>
        <div class="col-md-7">
            <selectivity list="toPortList" property="book.toPol" id="toPol_id" ng-model="book.toPol"></selectivity>
        </div>
       </div>
          </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
              <div class="form-group">
        <label class="col-md-5 control-label"> POD</label>
        <div class="col-md-7">
            <selectivity list="toPortList" property="book.toPod" id="toPod_id" ng-model="book.toPod"></selectivity>
        </div>
       </div>
          </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
               <div class="form-group">
        <label class="col-md-5 control-label"> FPOD</label>
        <div class="col-md-7">
            <selectivity list="toPortList" property="book.toFpod" id="tofpod_id" ng-model="book.toFpod"></selectivity>
        </div>
       </div>
          </div>
       
     </div>
    
    
     
    </div>
    <div class="text-center">
     <div class="row">
      <div class="col-md-12 ">
       <security:authorize access="hasRole('${form_code}_${search}')">
        <button class="btn btn-success" type="submit" tooltip="Search">
         <i class="fa fa-search"></i>
        </button>
       </security:authorize>
    
              <a id="tbbulkExport" style="display:none" href="filePath/BulkUpload_QUOT.xls" download="BulkUpload_QUOT.xls"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>


