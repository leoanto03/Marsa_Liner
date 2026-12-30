<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
	st-table="displayedCollection" st-safe-src="rowCollection">
				<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
				
  <%-- <input type="hidden" value="${form_code}" id="form_code_id" /> --%>
   <div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
 			<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales</a></li>
				<li><a x-ui-sref="app.salesmarketing.deadfreight.dfrobquote">Dead Freight</a>
				</li>
				<li><a x-ui-sref="app.salesmarketing.deadfreight.dfrobquote">
						DF Rob Quote</a></li>
				<li><a x-ui-sref="#">Add</a></li>
			</ol>
		</div>
			<div class="panel-body">
				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-12 col-lg-12"
						>
						
						<!-- <div class="row"> -->
					
							<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-2">Month</label>
									<div class="col-md-5">
										   <selectivity list="Monthlist" property="dfrobquote.dfrobHeader.month" id="vessel_id"></selectivity></div>
										  
								</div>
									</fieldset>
							</div>

							
							
							<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-2">Year</label>
									<div class="col-md-5">
										   <selectivity list="Yearlist" property="dfrobquote.dfrobHeader.year" id="vessel_id"></selectivity></div>
										 
								</div>
								</fieldset>
							</div>
							<!-- </div> -->
							
						
					</div>
				</div>
			
<br>
		
			
				<div class="table-responsive clear">
							<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								<th class="sorting width_10" >Service</th>
								<th class="sorting width_10" >Customer</th>
								<th class="sorting width_10" >Qty(teus)</th>
								<th class="sorting width_10" >Amount(USD)</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in dfrobquote.dfrobDtl" >
							<tr>
								<td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
								<td class="sorting ">
								
									
										   <selectivity list="servicelist" property="row.service" id="service_id"></selectivity>
								</td>
								<td class="sorting ">
									
										   <selectivity list="customerlist" property="row.customer" id="customer_id"></selectivity>
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.qty" 
										name="qty" >
								</td>
								<td class="sorting ">
									<input type="text" class="form-control input-sm" ng-model="row.rate" 
										name="rate" >
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5">
			      		<div class="col-md-4">
			          		  <button ng-click="addInterestDtlRow(dfrobquote.dfrobDtl)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
					            <i class="fa fa-plus"></i>
					           </button>
					           <button ng-click="removeInterestDtlRow(dfrobquote.dfrobDtl)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
					            <i class="fa  fa-trash-o"></i>
					           </button>
			          	</div>
			        </div>
				</div>
				<!-- </div> -->
			<!-- /panel-body -->
			<div class="row">
          <div class="col-md-12">
          	<div class="form-actions">
	           <button class="btn btn-success ng-scope ng-pristine ng-valid ng-touched" ng-click="savedfrobquote()" style="">
	        		<i class="fa fa-save"></i>Save
	       		</button>
	       		<button class="btn btn-danger  ng-pristine ng-valid ng-touched" type="button" id="cancel" ng-model="cancel" ng-click="cancel();" style="">
        <i class="fa fa-close"></i>
        Cancel
       </button>
           	</div> <!-- /form-actions -->
          </div> <!-- /col-sm-12 -->
         </div>
         </div>
			</div>
			</div>
		</div>
		</div>
		
