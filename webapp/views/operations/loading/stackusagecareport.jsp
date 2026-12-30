<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 12px;
	font-size: 14px;
	vertical-align: middle;
}

.table>thead>tr>th {
	padding: 0px 14px 0px 14px;
	font-size: 12px;
}
/*  .tempColor>th {
  background: #4caf50 !important;
}	 */
.tempColor>th { 
	padding: 0px 14px 0px 14px !important;
	font-size: 12px !important;
	background: #42a5f5 !important;
	vertical-align: bottom !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Report</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Stack Usage  CA Report</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-body">
					<form name="summaryObjensesForm" class="form-horizontal">
						<div class="row">
					<!-- 		<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Vessel</label>
										<div class="col-md-7">
											<selectivity list="defaultvesselist"
												property="loadingSummary.vesselId" id="vesselId"></selectivity>

										</div>
									</div>
								</fieldset>
							</div> -->
						<!-- 	<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Voyage</label>
										<div class="col-md-7">
											<selectivity list="voyageList"
												property="loadingSummary.voyageNo" name="voyage"
												data-ng-model="loadingSummary.voyageNo" object="voyage"></selectivity>
										</div>

									</div>
								</fieldset>
							</div> -->
							
							<div class="col-xs-4 col-md-4">
          <div class="form-group">
        <label class="col-md-4 control-label">STACK USAGE</label>
      
         <div class="col-md-7">
           <input type="text" class="text-left form-control input-sm" name="stackusage"
            friendly-name="stackusage" id="stackusage" 
             ng-model="loadingSummary.stackusage" >
          </div>
       </div>  
        </div>  
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">POL</label>
										<div class="col-md-7">
											<selectivity list="polList" property="loadingSummary.pol"
												name="pol"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">POD</label>
										<div class="col-md-7">
											<selectivity list="polList" property="loadingSummary.pod"
												name="pod"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="loadingSummary.fromDate"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">To
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="loadingSummary.toDate"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label"> Status </label>
										<div class="col-md-7">
											<select class="form-control"
												data-ng-model="loadingSummary.status">
												<option value="B">All</option>
												<option value="A">Correction Approved</option>
												<option value="R">Correction Rejected</option>
												<option value="P">Correction Requested</option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							<!-- <div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">HUB</label>
										<div class="col-md-7">
											<selectivity list="companyList"
												property="loadingSummary.companyCode" name="companyCode"></selectivity>
										</div>
									</div>
								</fieldset>
							</div> -->
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Correction Id</label>
										<div class="col-md-7">
											<input type="text" id="correctionId" class="form-control input-sm"
												ng-model="loadingSummary.correctionId" name="correctionId">
										</div>
									</div>
								</fieldset>
							</div>

						</div>
					</form>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12 ">
								<security:authorize access="hasRole('${form_code}_${search}')">
									<button class="btn btn-success" type="button"
										ng-click="onSearchca(loadingSummary)">
										<i class="fa fa-search"> </i> View Report
									</button>
									
								</security:authorize>
								
							<!-- <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="stackcaExport" stype="display:none"
					href="filePath/StackCA.xls" download="StackCA.xls"></a>
					
					
       </button> -->
								<security:authorize access="hasRole('${form_code}_${export}')">
									<button id="exportXl" class="btn btn-primary"
										data-ng-if="correction.length > 0" data-ng-click="excel();"
										type="button">
										<i class="fa fa-print"></i> Export Excel Detailed
									</button>
								</security:authorize>
							</div>
						</div>
					</div>
				</div>
				<div class="panel-body">
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection" st-safe-src="correction">
							<div class="panel-body padding-0">
								<div class="table-responsive ">
									<br>
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_2 text-center">SYM</th>
												<th class="width_1 text-center">S.No</th>
											
												<th class="width_7 text-center">CA No</th>
												<th class="width_7 text-center">POL</th>
												<th class="width_7 text-center">POD</th>
												<!-- <th class="width_7 text-center">STATUS</th> -->
												
												<th class="width_7 text-center">STACK INVOICE</th>
									        	<th class="width_7 text-center">STACK USAGE</th>
												<th class="width_7 text-center">REQUESTED BY</th>
												<th class="width_7 text-center">REQUESTED DATE</th>
												<th class="width_7 text-center">REJECTED BY</th>
												<th class="width_7 text-center">REJECTED DATE</th>
													<th class="width_7 text-center">APPROVED BY</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											data-ng-repeat="objCorrection in displayedCollection">
											<tr style="background: #B6C6CA;">
									<td><span
                                           ><i
data-ng-class="!objCorrection.isSubList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
data-ng-click="loadSubListCA($index)"></i></span></td> 

 												<td class="sorting">{{$index+1}}</td>
												<td class="sorting">{{objCorrection.correctionId}}</td>
												<td class="sorting">{{objCorrection.pol}}</td>
												<td class="sorting">{{objCorrection.pod}}</td>
												<!-- <td class="sorting">{{objCorrection.status}}</td> -->
												
												<td class="w-s-no">{{objCorrection.stackinvoice}}</td>
												<td class="w-s-no">{{objCorrection.stackusage}}</td>
												<td class="w-s-no">{{objCorrection.requestby}}</td>
											   <td class="w-s-no">{{objCorrection.requestdate}}</td>
												
											   <td class="w-s-no">{{objCorrection.rejectby}}</td>
											 
											  	<td class="w-s-no">{{objCorrection.rejecteddate}}</td>
											  	<td class="w-s-no">{{objCorrection.approvedby}}</td>
											   
											   
																								
												
												
											</tr>
										<tr class="tempColor"
											data-ng-if="objCorrection.isSubList" ">
										
										
												<th></th>
												<th class="width_1 text-center">S.No</th>
												<th class="width_7 text-center">CA No</th>
												<th class="width_7 text-center">CONTAINER NO</th>
												<th class="width_7 text-center">LOAD PORT</th>
												<th class="width_7 text-center">DESTINATION</th>
												<th class="width_7 text-center">ROTATION NO</th>
												
											</tr>
											<tr
											
										 
											    data-ng-repeat="(trIndex,subcorrectionlist) in objCorrection.subCorrectionReqList"
												data-ng-if="objCorrection.subCorrectionReqList.length > 0 && objCorrection.isSubList">
												<td></td>
											<td class="sorting ">{{trIndex+1}}</td>	
												<td class="sorting">{{subcorrectionlist.correctionId}}</td>
												<td class="sorting">{{subcorrectionlist.cnno}}</td>
												<td class="sorting">{{subcorrectionlist.loadport}}</td>
												<td class="sorting">{{subcorrectionlist.distinationport}}</td>
												<td class="w-s-no">{{subcorrectionlist.rotationno}}</td>
												
											</tr> 

										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
