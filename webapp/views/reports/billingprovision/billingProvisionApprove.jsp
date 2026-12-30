<style>
.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default">
			<div>
				<label><b>OWN VOYAGE LIST</b></label>
			</div>
			<div class="panel-body float-left padding-0"
				st-table="displayedCollection" st-safe-src="searchList">
				<div class="table-responsive">
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="sorting width_8 text-center padding-both-side-5"
									st-sort="vesselName">VESSEL NAME</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="voyageCode">VOYAGE CODE</th>
								<th class="sorting width_6 text-center padding-both-side-5"
									st-sort="sectorCode">SECTOR CODE</th>
								<!-- <th class="sorting width_7 text-center padding-both-side-8"
									st-sort="blNo">BL NO</th> -->
								<th class="sorting width_6 text-center padding-both-side-5"
									st-sort="portCode">POL</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="podCode">POD</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="customerName">CUSTOMER</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="totalTues">TOTAL TUES</th>
								<th class="sorting width_6 text-center padding-both-side-5">PROVISION
									AMOUNT</th>
								<th class="sorting width_6 text-center padding-both-side-5">Actual
									Amount</th>
							</tr>

						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objBillingProvisionItem) in displayedCollection">
								<td tooltip="{{objBillingProvisionItem.vesselName}}"
									class="width_8 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.vesselName"></td>
								<td tooltip="{{objBillingProvisionItem.voyageCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.voyageCode"></td>
								<td tooltip="{{objBillingProvisionItem.sectorCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.sectorCode"></td>
								<!-- <td tooltip="{{objBillingProvisionItem.blNo}}"
									class="width_7 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.blNo"></td> -->
								<td tooltip="{{objBillingProvisionItem.portCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.portCode"></td>
								<td tooltip="{{objBillingProvisionItem.podCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.podCode"></td>
								<td tooltip="{{objBillingProvisionItem.customerName}}"
									class="width_6 text-center tool-tip-span"
									ng-bind="objBillingProvisionItem.customerName"></td>
								<td tooltip="{{objBillingProvisionItem.totalTues}}"
									class="width_6 text-center tool-tip-span"
									ng-bind="objBillingProvisionItem.totalTues"></td>
								<td tooltip="{{objBillingProvisionItem.provisionAmount}}"
									class="width_6 text-center tool-tip-span"
									ng-bind="objBillingProvisionItem.provisionAmount"></td>
								<td class="width_6"><input type="text"
									class="form-control input-sm input-remarks padding-both-side-2"
									name="actualAmount{{trIndex}}" id="actualAmount{{trIndex}}"
									ng-model="objBillingProvisionItem.actualAmount"
									ng-keyup="calculateActualAmountOwn(objBillingProvisionItem,objBillingProvisionItem.actualAmount)"></td>

							</tr>
						</tbody>
					</table>
					<br>
					<div class="padding-right-5">
						<div class="col-md-6"></div>
						<div class="col-md-6">
							<div class="form-group">
								<div class="col-md-3"></div>
								<div class="col-md-3">
									<label class="col-md-6 control-label ">Total </label>
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalProvisionAmountOwn" readonly
										name="Provision Total Own" placeholder="0.0">
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalActualAmountOwn" readonly
										name="Actual Total Own" placeholder="0.0">
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<br>
			<div>
				<label><b>THIRD PARTY VOYAGE LIST</b></label>
			</div>
			<div class="panel-body float-left padding-0"
				st-table="displayedCollection1" st-safe-src="searchListNew">
				<div class="table-responsive">
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="sorting width_8 text-center padding-both-side-5"
									st-sort="vesselName">VESSEL NAME</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="voyageCode">VOYAGE CODE</th>
								<th class="sorting width_6 text-center padding-both-side-5"
									st-sort="sectorCode">SECTOR CODE</th>
								<!-- <th class="sorting width_7 text-center padding-both-side-8"
									st-sort="blNo">BL NO</th> -->
								<th class="sorting width_6 text-center padding-both-side-5"
									st-sort="portCode">POL</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="podCode">POD</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="customerName">CUSTOMER</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="totalTues">TOTAL TUES</th>
								<th class="sorting width_6 text-center padding-both-side-5">PROVISION
									AMOUNT</th>
								<th class="sorting width_6 text-center padding-both-side-5">Actual
									Amount</th>
							</tr>

						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objBillingProvisionItem) in displayedCollection1">
								<td tooltip="{{objBillingProvisionItem.vesselName}}"
									class="width_8 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.vesselName"></td>
								<td tooltip="{{objBillingProvisionItem.voyageCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.voyageCode"></td>
								<td tooltip="{{objBillingProvisionItem.sectorCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.sectorCode"></td>
								<!-- <td tooltip="{{objBillingProvisionItem.blNo}}"
									class="width_7 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.blNo"></td> -->
								<td tooltip="{{objBillingProvisionItem.portCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.portCode"></td>
								<td tooltip="{{objBillingProvisionItem.podCode}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objBillingProvisionItem.podCode"></td>
								<td tooltip="{{objBillingProvisionItem.customerName}}"
									class="width_6 text-center tool-tip-span"
									ng-bind="objBillingProvisionItem.customerName"></td>
								<td tooltip="{{objBillingProvisionItem.totalTues}}"
									class="width_6 text-center tool-tip-span"
									ng-bind="objBillingProvisionItem.totalTues"></td>
								<td tooltip="{{objBillingProvisionItem.provisionAmount}}"
									class="width_6 text-center tool-tip-span"
									ng-bind="objBillingProvisionItem.provisionAmount"></td>
								<td class="width_6"><input type="text"
									class="form-control input-sm input-remarks padding-both-side-2"
									name="actualAmount{{trIndex}}" id="actualAmount{{trIndex}}"
									ng-model="objBillingProvisionItem.actualAmount"
									ng-keyup="calculateActualAmountTp(objBillingProvisionItem,objBillingProvisionItem.actualAmount)"></td>

							</tr>
						</tbody>
					</table>
					<br>
					<div class="padding-right-5">
						<div class="col-md-6"></div>
						<div class="col-md-6">
							<div class="form-group">
								<div class="col-md-3"></div>
								<div class="col-md-3">
									<label class="col-md-6 control-label ">Total </label>
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalProvisionAmountTP" readonly
										name="Provision Total TP" placeholder="0.0">
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalActualAmountTP" readonly name="Actual Total TP"
										placeholder="0.0">
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-success" type="submit"
							data-ng-click="openDatePopup(displayedCollection,displayedCollection1)"
							type="submit" id="approvebutton" ng-disabled="approveEnable">
							<i class="fa fa-save"></i> Approve
						</button>
						<button class="btn btn-danger" ng-click="cancel()" type="button">Cancel</button>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
<script type="text/ng-template" id="billingprovisionposting">  
<div class="wrapper-md">
  <div class="panel-body float-right padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date</legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">Approve Date<span style="color:red;">*</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="bill_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="billingProvision.billApprovedDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>