<style>
.ngdialog-content {
	width: 74% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}

.booking-request-video-player {
	width: 100%;
	height: 480px;
	margin: 0 auto;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb in line-block padding-left-10">
    <li>
     <a>Operations</a>
    </li>
    <li>
   <a>Transhipment</a>
    </li>
    <li>
     <a>Transhipment Loading</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" name="transhipmentLoadingForm" method="post" role="form" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12">
      <div class="form-group">
       <label class="col-md-4 col-md-offset-1 control-label">FROM PORT</label>
       <div class="col-md-2 inputGroupContainer">
     <select ng-model="pot" multiple="multiple"
              id="pol"  name="pol" ng-options="option for option in polList"
              >
         </select>
     <!--    <selectivity list="portList" property="transhipmentLoading.pot" id="pot_id" ng-model="transhipmentLoading.pot" name="pot_id" validation="required"
         friendly-name="POT" form-name="transhipmentLoadingForm"></selectivity>  -->
       
       </div>
      </div>
      <div class="form-group ">
       <label class="col-md-4 col-md-offset-1 control-label">TO PORT</label>
       <div class="col-md-2 inputGroupContainer">
        <selectivity list="portList" property="transhipmentLoading.fpod" id="fpod_id" ng-model="transhipmentLoading.fpod" name="fpod_id" validation="required"
         friendly-name="FPOD" form-name="transhipmentLoadingForm"></selectivity>
       </div>
      </div>
      <div class="form-group ">
       <label class="col-md-4 col-md-offset-1 control-label">FPOD</label>
       <div class="col-md-2 inputGroupContainer">
        <selectivity list="portList" property="transhipmentLoading.finalpod" id="fpod_id" ng-model="transhipmentLoading.finalpod" name="finalpod_id" validation="required"
         friendly-name="FinalPOD" form-name="transhipmentLoadingForm"></selectivity>
       </div>
      </div>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-info" type="button" ng-click="getPopupData()">Pending Allocation</button>
       <button class="btn btn-success" type="submit" ng-click="assignVoyage(transhipmentLoadingForm,transhipmentLoading)">Search For Allocation</button>
      </div>
     </div>
    </div>
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <span class="padding-left-10">
       <a class="btn btn-success btn-sm" data-ng-click="helpVideo()"> Transhipment Loading Help </a>
      </span>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<script type="text/ng-template" id="helpDialogBox">
  <%@include file="transloadingSerchhelp.jsp"%>
 </script>
<script type="text/ng-template" id="TransLoadingSearchHelpModal">
<div class="modal-header"> Trans Load Help </div>
<div class="row">
<div class="width_95 m-n-auto">
	<iframe title='YouTube video player' class='booking-request-video-player' type='text/html'
        width='1024' height='768' src='feederhelpvideos/Transhipment_Loading.mp4'
        type='application/x-shockwave-flash' allowscriptaccess='always' allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>

 </script>