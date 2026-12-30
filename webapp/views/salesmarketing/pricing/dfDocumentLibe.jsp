<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<style>
.form-horizontal .book-widget-row {
	padding: 20px 35px 10px 0px;
}
</style>
<div class="wrapper-md" ng-controller="dfDocumentLibeCtrl">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Pricing</a></li>
				<li><a>Dead Freight</a></li>
				<li><a>DF Document Library</a></li>
			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="dfdocList">
			<div class="panel-body float-left padding-0">
				<form class="form-horizontal">
					<br>
					<div class="row">
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-4 control-label">Sector</label>
								<div class="col-md-5">
									<selectivity list="sectorList" property="dfdocument.sector"
										id="sector" ng-model="dfdocument.sector" name="sector"
										friendly-name="Service" form-name="dfdocumentForm"
										validation="required"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-4 control-label">Customer</label>
								<div class="col-md-5">
									<selectivity list="customerList" property="dfdocument.customer"
										id="customer" ng-model="dfdocument.customer" name="customer"
										friendly-name="Customer" form-name="dfdocumentForm"
										validation="required"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-4 control-label">Port</label>
								<div class="col-md-5">
									<select id="port" multiple name="port"
										ng-model="dfdocument.port"
										ng-options="option.id as option.text for option in polList"
										data-dropdownmultiselect>
									</select>
								</div>
							</div>
						</div>
					</div>
				</form>

				<br>
				<div class="exportXl"></div>
				<div class="row text-center">
					<div class="col-md-15 ">
						<fieldset>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" id="search" type="button"
									tooltip="Search" ng-click="viewReport(dfdocument)">
									<i class="fa fa-search"></i> Search
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-primary" type="button" ng-click="add()"
									tooltip="Add">
									<i class="fa fa-plus"></i>
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${upload}')">
								<button class="btn btn-success" type="button"
									ng-click="fileUpload()" tooltip="bulkprint">
									<i class="fa fa-upload"></i> Upload
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary"
									ng-click="excelReport(dfdocument)">
									<i class="fa fa-download"> </i>Export Excel
								</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" tooltip="Reset"
								ng-click="resetData()">
								<i class="fa fa-undo"></i>
							</button>
						</fieldset>
					</div>

				</div>

				<br> <br>
				<div class="panel-body float-left padding-0">
					<div class="table-responsive">
						<table
							class="table table-striped b-t b-light table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="sorting width_5" st-sort="pol">Sector</th>
									<th class="sorting width_10" st-sort="companyName">Customer</th>
									<th class="sorting width_10" st-sort="name">Type</th>
									<th class="sorting width_5" st-sort="name">ContractType</th>
									<th class="sorting width_5" st-sort="designation">Port
										Involved</th>
									<th class="sorting width_5" st-sort="contactNumber">BSA
										TEU</th>
									<th class="sorting width_8" st-sort="emailId">BSA WGT (MT
										/ TEU)</th>
									<th class="sorting width_8" st-sort="remarks">Base Rate
										(USD / TEU)</th>
									<th class="sorting width_5" st-sort="designation">Shipping
										Term</th>
									<th class="sorting width_10" st-sort="contactNumber">Effective
										From</th>
									<th class="sorting width_10" st-sort="emailId">End On</th>
									<th class="sorting width_5" st-sort="remarks">Duration
										(month)</th>
									<th class="sorting width_5" st-sort="remarks">Termination
										(days)</th>
									<th class="sorting width_10" st-sort="remarks">Remarks</th>
									<th class="sorting width_5" st-sort="remarks">Attached
										File</th>
									<th class="text-center width_5">Action</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">

								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="dfdocList in displayedCollection">
									<td class="sorting width_5">{{ dfdocList.sector }}</td>
									<td class="sorting width_10">{{ dfdocList.customer }}</td>
									<td class="sorting width_10">{{ dfdocList.dftype }}</td>
									<td class="sorting width_5">{{ dfdocList.contractType }}</td>
									<td class="sorting width_15">{{ dfdocList.port }}</td>
									<td class="sorting width_5">{{ dfdocList.bsateu }}</td>
									<td class="sorting width_5">{{ dfdocList.bsawgt }}</td>
									<td class="sorting width_5">{{ dfdocList.bsarate }}</td>
									<td class="sorting width_5">{{ dfdocList.shippment }}</td>
									<td class="sorting width_10">{{ dfdocList.effectivefrom }}</td>
									<td class="sorting width_10">{{ dfdocList.endon }}</td>
									<td class="sorting width_5">{{ dfdocList.durationMonth }}</td>
									<td class="sorting width_5">{{ dfdocList.durationDays }}</td>
									<td class="sorting width_10">{{ dfdocList.remarks }}</td>
									<td class="sorting width_5">{{ dfdocList.attachedfile }}</td>

									<td class="td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa fa-pencil text-success text"
												data-ng-click="editRow(dfdocList,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${approve}')">
											<span data-toggle="tooltip" title="VERIFIED"
												class="text-right" style="margin-left: 10px;"
												ng-if="dfdocList.verifyflag=='Y'"> <i
												class="fa fa-check text-success"
												data-ng-click="verifiedRow()"></i>
											</span>
											<span data-toggle="tooltip" title="NOT VERIFIED"
												class="text-right" style="margin-left: 10px;"
												ng-if="dfdocList.verifyflag=='N'"> <i
												class="fa fa-check red"
												data-ng-click="verifyRow('Y',dfdocList.dfid,dfdocList)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span data-toggle="tooltip" title="Invalid"
												class="text-right" style="margin-left: 10px;"> <i
												class="fa fa-exclamation-circle text-danger-dker text"
												data-ng-click="deleteRow(dfdocList.dfid)" tooltip="Delete"></i>
											</span>
										</security:authorize></td>


								</tr>

							</tbody>
						</table>
						<a id="tbbulkExportNew" stype="display:none"
							href="filePath/DF_Summary_Sample_File.xlsx"
							download="DF_Summary_Sample_File.xlsx"></a>
					</div>
					<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</div>
		</div>
	</div>
</div>
<script type="text/ng-template" id="fileModal">
    <div class="modal-header">File Upload</div>
    <div class="row">
        <div class="col-lg-12">
            <div class="col-lg-12">
                <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)" accept=".xls,.xlsx,.xlsm" />
            </div>
        </div>
    </div>
    <div class="modal-footer">
		<a ng-click="downloadFileNew()">Download sample file <b style="color: red;font-size: 13px;">New!</b></a>
        <button class="btn btn-info" type="button" ng-click="uploadAgentFile('U')">Upload</button>
        <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
    </div>
</script>

<script type="text/ng-template" id="quotationinvaild">

<div class="modal-header">CONFIRMATION</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
Do you want to  Invaild the  Quotation?
  </div>
 </div> 
</div>
<div class="modal-footer">

 <button class="btn btn-info" type="button" ng-click="deleteconfirm()">YES</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>
</div>
 </script>

<script type="text/javascript">
	$(document).ready(function() {
		$('[data-toggle="popover"]').popover();
	});
</script>
