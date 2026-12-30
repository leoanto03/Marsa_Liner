<style>
.multiselect {
	width: 157px !important
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection1" st-safe-src="rowCollection1">

		<%@include file="/views/layout/panel-header.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id" />

		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<%-- <input type="hidden" id="companyCode" value="${user.companyCode}"> --%>
							<label class="col-md-5 control-label"> Company <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7">
								<selectivity list="companyList"
								property="voyageProvAlloc.companyCode" id="companyCode"
									object="account" ng-model="voyageProvAlloc.companyCode"
									name="companyCode"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Sailing From Date <span style="color: red;">*</span></label>
							<div class="col-md-6 control-label">
								<ng-bs3-datepicker ng-model="voyageProvAlloc.fromDate"
									placeholder="dd/mm/yyyy" date-format="DD/MM/YYYY"
									form-name="disbursementAccountForm" friendly-name="Date"
									form-name="disbursementAccountForm" id="fromDate" />
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Sailing To Date <span style="color: red;">*</span></label>
							<div class="col-md-6 control-label">
								<ng-bs3-datepicker ng-model="voyageProvAlloc.toDate"
									placeholder="dd/mm/yyyy" date-format="DD/MM/YYYY"
									form-name="disbursementAccountForm" friendly-name="Date"
									form-name="disbursementAccountForm" id="toDate" />
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Account Code</label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="accountList"
									property="voyageProvAlloc.accountHeadCode" id="accountHeadCode"
									object="account" ng-model="voyageProvAlloc.accountHeadCode"
									name="accountHeadCode"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel</label>
							<div class="col-md-7">
								<selectivity list="vesselList" property="voyageProvAlloc.vessel"
									ng-model="voyageProvAlloc.vessel" id="vessel" name="vessel"
									object="tempDropDownObj" friendly-name="Vessel"
									form-name="disbursementAccountForm"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="voyageList" property="voyageProvAlloc.voyage"
									ng-model="voyageProvAlloc.voyage" id="voyage" name="voyage"
									object="tempDropDownObj" friendly-name="voyage"
									form-name="disbursementAccountForm"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Port</label>
							<div class="col-md-6 control-label">
								<select ng-model="port" multiple="multiple" id="port_id"
									name="port_id"
									ng-options="option.id as option.text for option in portList"></select>
							</div>
						</div>
					</fieldset>
				</div>

			</div>
			<div align="center" class="form-actions">
				<div class="row text-center">
					<div class="col-md-12 ">

						<button ng-model="add" class="btn btn-success"
							class="btn btn-success" ng-click="viewreport()">
							<i class="fa fa-search"></i>View Report
						</button>

						<button class="btn btn-primary" ng-click="exportExcel()">
							<i class="fa fa-search"></i>Export Excel
						</button>

						<button ng-model="add" class="btn btn-success"
							style="background-color: red;" class="btn btn-success"
							ng-click="back()">
							<i class="fa fa-button"></i> Cancel
						</button>

						<!-- <button data-ng-click="resetTdrMlo();" type="button"
							class="btn btn-info" tooltip="Reset">
							<i class="fa fa-undo"></i> Reset
						</button> -->
					</div>
				</div>
			</div>
		</div>

		<div class="panel panel-default">
			<!--  <div class="panel-body float-left padding-0"> -->
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>

							<!--  <th class="sorting" st-sort="puchaseInvoiceNo">  Sector</th> -->
							<!-- <th class="sorting" st-sort="jvNo">Journal No</th> -->
							<th class="sorting" st-sort="partyInvoiceNo">Vessel</th>
							<th class="sorting" st-sort="puchaseInvoiceDate1">Voyage</th>
							<th class="sorting" st-sort="supplier">Port</th>
							<th class="sorting" st-sort="supplier">Sailing Date</th> 
							<th class="sorting" st-sort="description">Account Head</th>
							<th class="sorting" st-sort="description">Credit</th>
							<th class="sorting" st-sort="description">Debit</th>
							<th class="sorting" st-sort="description">Difference Amount</th>
							<!-- <th class="sorting" st-sort="createdBy">Item Description</th> -->
							<!--     <th class="sorting" st-sort="createdBy">TC Amount</th>
        <th class="sorting" st-sort="createdBy">BC Amount</th>
        <th class="text-center">Action</th> -->
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body" ng-repeat="objPuInvHdrLstBean in displayedCollection1">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">


							<!-- <td>
         <span>
        <a ng-click="printJournalVoucherDiv(objPuInvHdrLstBean.jvNo)">
    <span tooltip="{{objPuInvHdrLstBean.jvNo}}" class="tool-tip-span font-blue">{{objPuInvHdrLstBean.jvNo}}</span>
          </a></span>
          
        </td> -->
							<!-- <td class="sorting ">{{objPuInvHdrLstBean.journalSector}}</td> -->
							<td class="sorting ">{{objPuInvHdrLstBean.journalVessel}}</td>
							<td class="sorting ">{{objPuInvHdrLstBean.journalVoyage}}</td>
							<td class="sorting ">{{objPuInvHdrLstBean.portSequence}}</td>
							<td class="sorting ">{{objPuInvHdrLstBean.sailingdt}}</td>
							<td class="sorting ">{{objPuInvHdrLstBean.accountHeadName}}</td>
							<td class="sorting ">{{objPuInvHdrLstBean.cr | number:3}}</td>
							<td class="sorting ">{{objPuInvHdrLstBean.dr | number:3}}</td>
							<td class="sorting ">{{objPuInvHdrLstBean.journalCredit | number:3}}</td>
							<!-- <td class="sorting ">{{objPuInvHdrLstBean.chargeType}}</td> -->
							<%-- <td class="sorting ">{{objPuInvHdrLstBean.tcAmount | number:3}}</td>
        <td class="sorting ">{{objPuInvHdrLstBean.bcAmount | number:3}}</td>
        <td class=" td-actions text-center">
         <security:authorize access="hasRole('${form_code}_${modify}')">
          <span ng-if="objPuInvHdrLstBean.puchaseInvoiceNo.indexOf('PIA') > -1">
           <i class="fa  fa-pencil text-success text" data-ng-click="editPIARow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
          </span>
         </security:authorize>
        <security:authorize access="hasRole('${form_code}_${modify}')">
          <span ng-if="objPuInvHdrLstBean.puchaseInvoiceNo.indexOf('PDA') > -1">
           <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
          </span>
         </security:authorize> 
         
         <security:authorize access="hasRole('${form_code}_${modify}')">
          <span ng-if="objPuInvHdrLstBean.urIsEdit=='true'">
           <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
          </span>
         </security:authorize>
         <security:authorize access="hasRole('${form_code}_${delete}')">
          <span ng-if="objPuInvHdrLstBean.delete == true">
           <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
          </span>
         </security:authorize> 
        </td> --%>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- /panel-body -->
	</div>
</div>
<!-- </div> -->
<script type="text/ng-template" id="fileModal">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadPIFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadPIStatement()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
