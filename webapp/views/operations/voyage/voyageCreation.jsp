<link href="/css/schedule-voyage-handson.css" rel="stylesheet" type="text/css">
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
		 <div class="panel-heading panel-heading-form font-bold">
		   <ol class="breadcrumb inline-block padding-left-0">
		    <li>
		     <a>Finance</a>
		    </li>
		    <li>
		     <a x-ui-sref="app.finance.controlscreen">Control Screen</a>
		    </li>
		    <li>
		     <a x-ui-sref="app.finance.controlscreen.customer">Voyage Creation</a>
		    </li>
		   </ol>
		  </div>
	  <div class="panel-body">
		  <form class="form-horizontal" name="bookingRequestForm" role="form" ng-submit="saveVoyage();" novalidate>
         <div class="row m-t-sm">
	   <div class="col-sm-4 col-xs-4 ">
          <fieldset>
          <div class="form-group">
            <label class="col-md-5 control-label  vessel-text">Vessel Type  <span style="color: red;">*</span></label>
           
            <div class="col-md-7" >
	            <selectivity list="vesselTypeList" property="voyageHeader.vesselType" id="vessel_type_id"></selectivity>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-5 control-label">Activity Type  <span style="color: red;">*</span></label>
             <div class="col-md-7" >
            <selectivity list="activityTypes" property="voyageHeader.activityCode" id="activity_id"></selectivity>
            </div>
           </div>
          </fieldset>
         </div>
         <div class="col-sm-4 col-xs-4 ">
          <fieldset>
           <div class="form-group">
            <label class="col-md-5 control-label  vessel-text" >Vessel  <span style="color: red;">*</span></label>
            <div class="col-md-7" >
	            <selectivity list="vesselList" property="voyageHeader.vesselCode" id="vessel_id"></selectivity>
            </div>
           </div>
             <div class="form-group">
            <label class="col-md-5 control-label" >Voyage <span style="color: red;">*</span></label>
            <div class="col-md-7 inputGroupContainer">
            <input type="text" data-ng-model="voyageHeader.voyageId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            </div>
          </fieldset>
         </div>
         <div class="col-sm-4 col-xs-6 ">
          <fieldset>
            <div class="form-group hidden-group">
            <label class="col-md-5 control-label">Service  <span style="color: red;">*</span></label>
             <div class="col-md-7" >
            <selectivity list="serviceList" property="voyageHeader.sectorId" id="service_id"></selectivity>
            </div>
           </div>
          </fieldset>
         </div>
</div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success " id="save" type="submit" ng-click="validated=true" type="submit">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-danger " type="button" id="cancel" ng-model="clear" ng-click="clear();">
        <i class="fa fa-reply"></i>
        Reset
       </button>
      </div>
     </div>
    </div>
    </form>
</div>
<!-- </div> -->
 
</div>
</tabset>
</div>
