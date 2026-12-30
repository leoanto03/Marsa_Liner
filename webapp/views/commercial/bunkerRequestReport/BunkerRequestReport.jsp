<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Sales</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Commercial</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Bunker Request</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Bunker Request Report</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
    <br>
    <br>
     <div class="col-sm-12 col-md-2 col-lg-2">
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
      
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">From
											Date </label>
										<div class="col-md-7">
											<div class="input-group input-append date" id="tb_fromDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy" ng-model="bunkerRequestData.fromDate"
													name="fromDate" id="fromDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
           							
      
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>

									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">To Date
             							</label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="tb_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="bunkerRequestData.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>  
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-2 col-lg-2">
     </div>
    </div>
    <br>
    <br>
    <br>
   <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
        <button class="btn btn-primary" type="button" ng-click="exportExcel(bunkerRequestData)" tooltip="Excel Export">
         <i class="fa fa-download"></i> Excel Export				
         </button>
         <a id="excelExportBunkerReqReprt" style="display:none" ng-href={{bunkerRequestData.filePath}} download={{bunkerRequestData.fileName}}></a>
       <button class="btn btn-info" type="button" tooltip="Reset" ng-click="resetData()">
        <i class="fa fa-undo"></i>
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
