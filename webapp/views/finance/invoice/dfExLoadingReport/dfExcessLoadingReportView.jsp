<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}
.bootstrap-datetimepicker-widget{
 z-index:10000 !important;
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
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="dfExcessLoadingReportViewForm" >

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-2 control-label">Voyage</label>
								<label class="col-md-4 col-md-offset-2 control-label" style="margin-left: -13%;">{{viewData.voyageid}}</label>
							</div>
							<div class="form-group form-group-label-left" ng-if="viewData.subslot != 'BOX'">
								<label class="col-md-4 col-md-offset-2 control-label">Customer</label>
								<label class="col-md-4 col-md-offset-2 control-label" style="margin-left: -16%;">{{viewData.customer}}</label>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="searchList">

					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table id="dt_basic"
								class="table table-striped table-bordered table-hover dataTable no-footer"
								width="100%" role="grid" aria-describedby="dt_basic_info">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_7 text-center">Vessel</th>
										<th class="width_7 text-center">Voyage</th>
										<th class="width_7 text-center">Sector</th>
										<th class="width_7 text-center">Sub slot</th>
										<th class="width_15 text-center">Sailing Date</th>
										<th class="width_7 text-center">POL</th>
										<th class="width_7 text-center">POD</th>
										<th class="width_15 text-center">M-20</th>
										<th class="width_7 text-center">M-40</th>
										<th class="width_7 text-center">M-45</th>
										<th class="width_7 text-center">D-20</th>
										<th class="width_7 text-center">D-40</th>
										<th class="width_7 text-center">D-45</th>
										<th class="width_7 text-center">R-20</th>
										<th class="width_7 text-center">R-40</th>
										<th class="width_7 text-center">IMCO-20</th>
										<th class="width_7 text-center">IMCO-40</th>
										<th class="width_7 text-center">IMCO20 5.1</th>
										<th class="width_7 text-center">IMCO40 5.1</th>
										<th class="width_7 text-center">FLEXI-20</th>
										<th class="width_7 text-center">FLEXI-40</th>
										<th class="width_7 text-center">Total Teus</th>
										<th class="width_7 text-center">Total Tons</th>
										<th class="width_7 text-center">OOG SLOT LOSS</th>
										<th class="width_7 text-center">Remarks</th>
									</tr>
								</thead>

								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objLoadingSummary in displayedCollection">
										<td>{{objLoadingSummary.vessel}}</td>
										<td>{{objLoadingSummary.voyageid}}</td>
										<td>{{objLoadingSummary.sectorid}}</td>
										<td>{{objLoadingSummary.subslot}}</td>
										<td>{{objLoadingSummary.dfsailingdate}}</td>
										<td>{{objLoadingSummary.pol}}</td>
										<td>{{objLoadingSummary.pod}}</td>
										<td>{{objLoadingSummary.m20}}</td>
										<td>{{objLoadingSummary.m40}}</td>
										<td>{{objLoadingSummary.m45}}</td>
										<td>{{objLoadingSummary.d20}}</td>
										<td>{{objLoadingSummary.d40}}</td>
										<td>{{objLoadingSummary.d45}}</td>
										<td>{{objLoadingSummary.r20}}</td>
										<td>{{objLoadingSummary.r40}}</td>
										<td>{{objLoadingSummary.imco_20}}</td>
										<td>{{objLoadingSummary.imco_40}}</td>
										<td>{{objLoadingSummary.imco51_20}}</td>
										<td>{{objLoadingSummary.imco51_40}}</td>
										<td>{{objLoadingSummary.flexi_20}}</td>
										<td>{{objLoadingSummary.flexi_40}}</td>
										<td>{{objLoadingSummary.loadteus}}</td>
										<td>{{objLoadingSummary.loadtons}}</td>
										<td>{{objLoadingSummary.slotLoss}}</td>
										<td>{{objLoadingSummary.remarks}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-center">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
				
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="searchList1" ng-if="viewData.subslot == 'BOX'">

					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table id="dt_basic"
								class="table table-striped table-bordered table-hover dataTable no-footer"
								width="100%" role="grid" aria-describedby="dt_basic_info">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_7 text-center">Vessel</th>
										<th class="width_7 text-center">Voyage</th>
										<th class="width_7 text-center">Sector</th>
										<th class="width_7 text-center">Sub slot</th>
										<th class="width_15 text-center">Sailing Date</th>
										<th class="width_7 text-center">POL</th>
										<th class="width_7 text-center">POD</th>
										<th class="width_15 text-center">M-20</th>
										<th class="width_7 text-center">M-40</th>
										<th class="width_7 text-center">M-45</th>
										<th class="width_7 text-center">D-20</th>
										<th class="width_7 text-center">D-40</th>
										<th class="width_7 text-center">D-45</th>
										<th class="width_7 text-center">R-20</th>
										<th class="width_7 text-center">R-40</th>
										<th class="width_7 text-center">IMCO-20</th>
										<th class="width_7 text-center">IMCO-40</th>
										<th class="width_7 text-center">IMCO20 5.1</th>
										<th class="width_7 text-center">IMCO40 5.1</th>
										<th class="width_7 text-center">FLEXI-20</th>
										<th class="width_7 text-center">FLEXI-40</th>
										<th class="width_7 text-center">Total Teus</th>
										<th class="width_7 text-center">Total Tons</th>
										<th class="width_7 text-center">OOG SLOT LOSS</th>
										<th class="width_7 text-center">Remarks</th>
									</tr>
								</thead>

								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objLoadingSummary in displayedCollection">
										<td>{{objLoadingSummary.vessel}}</td>
										<td>{{objLoadingSummary.voyageid}}</td>
										<td>{{objLoadingSummary.sectorid}}</td>
										<td>{{objLoadingSummary.subslot}}</td>
										<td>{{objLoadingSummary.dfsailingdate}}</td>
										<td>{{objLoadingSummary.pol}}</td>
										<td>{{objLoadingSummary.pod}}</td>
										<td>{{objLoadingSummary.m20}}</td>
										<td>{{objLoadingSummary.m40}}</td>
										<td>{{objLoadingSummary.m45}}</td>
										<td>{{objLoadingSummary.d20}}</td>
										<td>{{objLoadingSummary.d40}}</td>
										<td>{{objLoadingSummary.d45}}</td>
										<td>{{objLoadingSummary.r20}}</td>
										<td>{{objLoadingSummary.r40}}</td>
										<td>{{objLoadingSummary.imco_20}}</td>
										<td>{{objLoadingSummary.imco_40}}</td>
										<td>{{objLoadingSummary.imco51_20}}</td>
										<td>{{objLoadingSummary.imco51_40}}</td>
										<td>{{objLoadingSummary.flexi_20}}</td>
										<td>{{objLoadingSummary.flexi_40}}</td>
										<td>{{objLoadingSummary.loadteus}}</td>
										<td>{{objLoadingSummary.loadtons}}</td>
										<td>{{objLoadingSummary.slotLoss}}</td>
										<td>{{objLoadingSummary.remarks}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-center">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
				
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
						<div class="form-group form-group-label-left">
								<label class="col-md-2 control-label">DF Invoice</label>
								<div class="panel panel-default panel-default-list"
					st-table="dfInvCollection" st-safe-src="dfInvList">

					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table id="dt_basic"
								class="table table-striped table-bordered table-hover dataTable no-footer"
								width="100%" role="grid" aria-describedby="dt_basic_info">
								<thead class="dataTables-Main-Head">
									<tr>
									<th class="width_7 text-center">Quotation No</th>
										<th class="width_7 text-center">Invoice No</th>
										<th class="width_7 text-center">Invoice Date</th>
										<th class="width_7 text-center">Invoice Amount</th>
										<th class="width_7 text-center">Provision Amount</th>
										<th class="width_7 text-center">Reference Number</th>
									</tr>
								</thead>

								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="(trIndex, row) in dfInvList">
										<td class="width_7 text-center">{{row.quotation_no}}</td>
										<td class="width_7 text-center">{{row.invoice_no}}</td>
										<td class="width_7 text-center">{{row.invoiceDt}}</td>
										<td class="width_7 text-center">{{row.inv_amount}}</td>
										<td ng-if="row.inv_amount == 0 && row.prov_amount > 0 && (row.jv_number == '' || row.jv_number == '-' || row.jv_number == 'null')"><input type="text" class="form-control text-right" name="prAmt{{trIndex}}" id="prAmt{{trIndex}}" ng-model="row.prov_amount" /></td>
										<td ng-if="row.prov_amount > 0 && row.jv_number != '' && row.jv_number != '-'"><input type="text" class="form-control text-right" name="prAmt{{trIndex}}" id="prAmt{{trIndex}}" ng-model="row.prov_amount" disabled="true" /></td>
										<td ng-if="row.inv_amount > 0">{{row.prov_amount}}</td>
										<td class="width_7 text-center">{{row.jv_number}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-center">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
				</div>
							</div>
							<div class="form-group form-group-label-left">
								<div><label class="col-md-2 control-label">Excess Invoice</label></div>
								<div class="panel panel-default panel-default-list"
					st-table="dfExInvCollection" st-safe-src="dfExInvList">

					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table id="dt_basic"
								class="table table-striped table-bordered table-hover dataTable no-footer"
								width="100%" role="grid" aria-describedby="dt_basic_info">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_7 text-center" ng-if="viewData.subslot == 'BOX'">Excess Quote</th>
										<th class="width_7 text-center">Provision Amount</th>
										<th class="width_7 text-center">Reference Number</th>
									</tr>
								</thead>

								<tbody class="dataTables-Main-Body" ng-if="viewData.subslot != 'BOX'">
									<tr>
									<td ng-if="excJv != '' && excJv != '-'"><input type="text" class="form-control text-right" name="prAmt" id="prAmt" ng-model="provamt" disabled="true" /></td>
										<td ng-if="excJv == '' || excJv == '-'"><input type="text" class="form-control text-right" name="prAmt" id="prAmt" ng-model="provamt" ng-blur = "provamtCheck(provamt)" /></td>
										<td class="width_7 text-center">{{excJv}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-center">No Records Found</td>
									</tr>
								</tbody>
								<tbody class="dataTables-Main-Body" ng-if="viewData.subslot == 'BOX'">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="(trIndex, row) in dfExInvList">
										<td class="width_7 text-center">{{row.quotation_no}}</td>
										<td ng-if="row.exc_jv_number != ''"><input type="text" class="form-control text-right" name="prAmt{{trIndex}}" id="prAmt{{trIndex}}" ng-model="row.prov_amount" disabled="true" /></td>
										<td ng-if="row.exc_jv_number == ''"><input type="text" class="form-control text-right" name="prAmt{{trIndex}}" id="prAmt{{trIndex}}" ng-model="row.prov_amount" /></td>
										<td class="width_7 text-center">{{row.exc_jv_number}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-center">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>					
				</div>
							</div>
						</fieldset>
					</div>
				</div>
				
				 <div class="form-actions">
		         <div class="row">
		          <div class="col-md-11 ">
		          <button id="exportXl" type="button" class="btn btn-success btn-m"
					ng-click="export(viewData)">Excess Report</button>
				<a id="excelExportDF" style="display: none"
					ng-href={{viewData.filePath}} download={{viewData.fileName}}></a>
		           	<button class="btn btn-primary"  ng-if="temp" ng-click="openDatePopup(viewData)">
		            	Submit
		           	</button>
		          </div>
		         </div>
		        </div>

			</form>
		</div>
	</div>
</div>
<script type="text/ng-template" id="estimateacctposting">  
 <div class="wrapper-md">
  <div class="panel-body float-right padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date</legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;">*</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="poplist.jvDate" placeholder='dd/mm/yyyy' />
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