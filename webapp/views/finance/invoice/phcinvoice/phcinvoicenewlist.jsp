<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap {
	white-space: nowrap;
}

.text-wrap-amtusd {
	padding: 8px 5px 8px 5px !important;
}

.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}

.card {
	transform: perspective(800px) translate3d(0px, 0px, -250px)
		rotateX(0deg) scale(0.9, 0.9);
	border-radius: 15px;
	border: 2px solid 98cce5;
	/* background-image: linear-gradient(to right top, #a6f9f2, #9df8ef, #94f7ec, #8bf5e9, #82f4e6, #7cf4e6, #75f5e6, #6ef5e6, #68f7ea, #62f9ed, #5cfbf1, #54fdf5); */
	box-shadow: 0 70px 40px -20px rgb(0 0 0/ 10%);
	transition: 0.4s ease-in-out transform;
	height: 50px;
	width: 13%;
	text-align: center;
	cursor: pointer;
	display: flex;
	flex-direction: column;
	justify-content: center;
	background: #13c5bd;
}

.container {
width: 100%;
padding: 15px;
box-shadow: 0 2px 16px rgba(0,0,0,.1);
border-radius: 20px;
background-color: snow;
}

.bold-line {
	border: none;
	height: 3px; /* You can adjust the thickness here */
	background-color: black; /* You can change the color here */
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.tab_box {
	width: 100%;
	display: flex;
	justify-content: space-around;
	align-items: center;
}

.tab_box .tab-btn {
	font-size: 20px;
	font-weight: 600;
	color: #919191;
	background: none;
	border: none;
	padding: 18px;
	cursor: pointer;
}

.tab_box .tab-btn.active {
	color: #7360ff;
}

.content_box {
	padding: 20px;
}

.content_box .content {
	display: none;
	animation: moving .5s ease;
}

@
keyframes moving {
	from {transform: translateX(50px);
	opacity: 0;
}

to {
	transform: translateX(0px);
	opacity: 1;
}

}
.content_box .content.active {
	display: block;
	padding: 10px;
}

.content_box .content h2 {
	margin-bottom: 10px;
}

</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0">

			<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
			<div
				class="panel-heading panel-heading-list padding-right-0 padding-left-0">
				<div class="row  m-n">
					<div
						class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
						<state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
					</div>
					<div class="col-md-6 text-right padding-right-0">
						<div class="row">
							<div class="col-md-6 p-r-3">
								<div class="btn btn-sm btn-info">
									<span ng-click="changeFont(3)"
										class="inline-block padding-both-side-2"> <i
										class="fa fa-font"></i>
									</span> <span ng-click="changeFont(1)"
										class="inline-block padding-both-side-2"> <i
										class="fa fa-plus"></i>
									</span> <span ng-click="changeFont(2)"
										class="inline-block padding-both-side-2"> <i
										class="fa fa-minus"></i>
									</span>
								</div>
								<button class="btn btn-sm btn-info" ng-click="refresh()">
									<i class="icon-refresh"></i>
								</button>
								<security:authorize access="hasRole('${form_code}_${upload}')">
									<button class="btn btn-sm btn-primary" ng-click="fileUpload()"
										ng-hide="hideUploadIcon">
										<span class="fa fa-upload"></span>
									</button>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${add}')">
									<button class="btn btn-sm btn-success" ng-click="add()"
										ng-hide="hideAddIcon">
										<span class="fa fa-plus"></span>
									</button>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${delete}')">
									<button class="btn btn-sm btn-danger"
										ng-click="deleteSelected()" ng-hide="hideEditIcon">
										<span class="fa fa-trash-o"></span>
									</button>
								</security:authorize>
								<!--  <button class="btn btn-sm btn-success"   id="btnStartStopWizard" value="Start Wizard" style="width:35mm" onClick="WizardScriptControl('START_STOP')">Sign
	     
	     </button> -->
							</div>
							<div class="col-md-6  p-l-0 p-r-0">
								<input type="text" st-search=""
									class="form-control input-sm p-tb-14 bg-white rounded padder"
									placeholder="Search">
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!-- /panel-heading -->
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel panel-default">
			<div class="form-body form-horizontal">
				<div class="row" align="left">
					<div class="col-md-12 ">
						<button class="btn btn-primary" type="button"
							data-ng-click="bulkPrint(rowCollection);">Bulk Print</button>
						<button class="btn btn-primary" type="button"
							data-ng-click="bulkPHCInvoiceMail(rowCollection);">Bulk
							Mail</button>
					</div>
				</div>
			</div>


			<div class="container">
				<div class="tab_box" style="display: flex; justify-content: center;">
					<button class="tab_btn active"
						style="border-radius: 10px; background-color: azure; font-size: x-large; font-weight: bolder; margin-left: -1%;" data-ng-click="handleClick('PHC')">PHC
						Invoice</button>
					<button class="tab_btn"
						style="border-radius: 10px; background-color: lawngreen; font-size: x-large; font-weight: bolder; margin-left: 1%;" data-ng-click="handleClick('THC')">THC
						Invoice</button>
				</div>
				<div class="content_box">
				
				<!-- PHC Invoice Start -->
				
					<div class="content active"
						style="border-radius: 20px; border-style: solid; border-width: 2px;border-color: aqua;">
						<div class="panel-heading font-bold" style="font-size: larger;"> PHC Invoice</div>
						<div class="form-body form-horizontal">
							<div class="row m-t-sm">
								<div class="col-sm-12 col-md-4 col-lg-4 ">
									<fieldset>

										<div class="form-group ">
											<label class="col-md-5 control-label">Vessel <span
												style="color: red;"> *</span></label>
											<div class="col-md-6">
												<selectivity list="vesselphcList"
													property="creditnoteAcctData.vessel" id="vessel"
													object="vessel" name="vessel"
													ng-model="creditnoteAcctData.vessel" validation="required"
													friendly-name="vessel" form-name="creditNoteForm"></selectivity>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label">Invoice</label>
											<div class="col-md-6 inputGroupContainer">
												<input type="text"
													data-ng-model="creditnoteAcctData.invoiceNo"
													class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
											</div>
										</div>
										<div class="form-group ">
											<label class="col-md-5 control-label">Pod <span
												style="color: red;"> *</span></label>
											<div class="col-md-6">
												<selectivity list="portphcList"
													property="creditnoteAcctData.pod" id="vessel" object="pod"
													name="pod" ng-model="creditnoteAcctData.pod"
													friendly-name="pod" form-name="creditNoteForm"
													validation="required"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>
								<div class="col-sm-12 col-md-4 col-lg-4 ">
									<fieldset>
										<div class="form-group ">
											<label class="col-md-5 control-label">Voyage <span
												style="color: red;"> *</span></label>
											<div class="col-md-6">
												<selectivity list="voyageList"
													property="creditnoteAcctData.voyage" id="cmbAccountName"
													object="voyage" name="voyage"
													ng-model="creditnoteAcctData.voyage" validation="required"
													friendly-name="voyage" form-name="creditNoteForm"></selectivity>
											</div>
										</div>
										<div class="form-group ">
											<label class="col-md-5 control-label p-l-0">Customer
												<span style="color: red;"> *</span>
											</label>
											<div class="col-md-6">
												<selectivity list="mloList"
													property="creditnoteAcctData.customerCode"
													id="customerCode" object="customerCode" name="customerCode"
													ng-model="creditnoteAcctData.customerCode"
													friendly-name="Customer" form-name="creditNoteForm"
													validation="required"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>
								<div class="col-sm-12 col-md-4 col-lg-4 ">
									<div class="form-group">
										<label class="col-md-5 control-label">Invoice Date </label>
										<div class="col-md-6">
											<ng-bs3-datepicker
												data-ng-model="creditnoteAcctData.invoiceDate"
												id="invoiceDate" name="invoiceDate"
												data-ng-change="checkDatesCL(creditnoteAcctData.invoiceDate)"
												friendly-name="Invoice Date" validation="required" />
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">Pol <span
											style="color: red;"> *</span></label>
										<div class="col-md-6">
											<selectivity list="portphcList"
												property="creditnoteAcctData.pol" id="vessel" object="pol"
												name="pol" ng-model="creditnoteAcctData.pol"
												validation="required" friendly-name="pol"
												form-name="creditNoteForm"></selectivity>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div align="center">
							<div class="row">
								<div class="col-md-12" style="padding-bottom: 1%;">
									<security:authorize access="hasRole('${form_code}_${search}')">
										<button class="btn btn-success" type="button"
											data-ng-click="searchPHCInvoiceDtl();">
											<i class="fa fa-search"></i> Search
										</button>

										<button class="btn btn-info" type="reset"
											class="btn btn-success" ng-click="formreset()">
											<i class="fa fa-undo"> </i>Reset
										</button>
										<a id="PHCExport" style="display: none"
											href="filePath/PHCInvoiceReport.xlsx"
											download="PHCInvoiceReport.xlsx"></a>
										<button class="btn btn-primary" ng-click="exportExcel()">
											<i class="fa fa-download"> </i>Export Excel
										</button>
									</security:authorize>
								</div>
							</div>
						</div>

						<div class=" " st-table="displayedCollection"
							st-safe-src="rowCollection">
							<div class="table-responsive ">
								<table id="dt_basic"
									class="table table-striped table-bordered table-hover dataTable no-footer"
									width="100%" role="grid" aria-describedby="dt_basic_info">
									<thead class="dataTables-Main-Head">
										<tr role="row">
											<th class="width_1"></th>
											<th class="sorting text-center width_8" st-sort="">Invoice
												No</th>
											<th class="sorting text-center width_10" st-sort="">Date</th>
											<th class="sorting text-center width_10" st-sort="">Vessel</th>
											<th class="sorting text-center width_10" st-sort="">Voyage</th>
											<th class="sorting text-center width_10" st-sort="">BL
												No.</th>
											<th class="sorting text-center width_15" st-sort="">Payer</th>
											<th class="sorting text-center width_15" st-sort="">Cust.</th>
											<th class="sorting text-center width_15" st-sort="">Pol</th>

											<th class="sorting text-center width_15" st-sort="">Pod</th>

											<th class="width_15 text-center">Action</th>
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="objListItem in displayedCollection">
											<!-- <td class="width_1" cs-select="objListItem"></td> -->
											<td class="width_1"><label class="i-checks m-b-none">
													<input type="checkbox" ng-model="objListItem.select"
													id="select{{trIndex}}"><i></i>
											</label></td>

											<td class="width_8"><span> <a
													ng-click="viewPHCInvoice(objListItem.phcinvoiceCode)">
														<span tooltip="{{objListItem.phcinvoiceCode}}"
														class="tool-tip-span font-blue"
														ng-bind="objListItem.phcinvoiceCode"></span>
												</a></span></td>
											<td class="width_10" ng-bind="objListItem.phcinvoiceDate"></td>
											<td class="width_10" ng-bind="objListItem.vesselName"></td>

											<td class="width_10" ng-bind="objListItem.voyage"></td>

											<td class="width_10" ng-bind="objListItem.blNo"></td>
											<td class="width_15" ng-bind="objListItem.accountName"></td>
											<td class="width_15" ng-bind="objListItem.mloName"></td>
											<td class="width_10" ng-bind="objListItem.pol"></td>

											<td class="width_10" ng-bind="objListItem.pod"></td>

											<td class="width_15"><select class="input-sm"
												ng-model="objListItem.printList" id="printSelect{{$index}}">
													<option value="both">Both</option>
													<option value="usd">USD</option>
													<option value="local">Local</option>
											</select> <%-- <security:authorize access="hasRole('${form_code}_${send_mail}')"> --%>
												<span class="cursor-pointer padding-left-10 font-blue"><i
													class="icon-envelope red text-success"
													data-ng-click="sendPHCInvoiceMail(objListItem.phcinvoiceCode,objListItem.printList)"></i></span>
												<%-- </security:authorize> --%> <%-- <security:authorize access="hasRole('${form_code}_${print}')"> --%>
												<span
												data-ng-click="printPHCInvoice(objListItem.phcinvoiceCode,objListItem.printList)"
												id="{{objListItem.phcinvoiceCode}}"
												class=" glyphicon glyphicon-print cursor-pointer font-grey padding-left-10"></span>
												<%-- </security:authorize> --%> <security:authorize
													access="hasRole('${form_code}_${delete}')">

													<span class="cursor-pointer  padding-left-10"
														ng-if="objListItem.isLast=='Y'"> <i
														class="fa fa-trash-o text-danger-dker text"
														data-ng-click="deletePHCInvoice(objListItem.phcinvoiceCode,$index)"></i>
													</span>

												</security:authorize></td>
											<%-- <td class="td-actions text-center">
	        <security:authorize access="hasRole('${form_code}_${modify}')">
	        <span class="width_15">
	         <i class="fa fa-pencil text-success text" data-ng-click="editRowBtn(objListItem.phcinvoiceCode)" tooltip="Edit"></i>
	        </span>
	        </security:authorize>
	        <security:authorize access="hasRole('${form_code}_${delete}')">
	        <span class="width_15">
	         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objListItem.phcinvoiceCode,$index)" tooltip="Delete"></i>
	        </span>
	        </security:authorize>
	       </td> --%>
										</tr>
									</tbody>
								</table>
							</div>
							<footer class="panel-footer">
								<!-- <span class="width_10 td-actions b-a r-5x"><i class="fa fa-check text-dark text" data-ng-click="ApproveCreditNote(displayedCollection)" tooltip="Approve"></i></span> -->
								<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
							</footer>
						</div>

					</div>
					<!-- PHC Invocie End -->
					<!-- THC Invoice Start -->
					<div class="content"
						style="border-radius: 20px; border-style: solid; border-width: 2px;border-color: lawngreen;">
						<div class="panel-heading font-bold" style="font-size: larger;"> THC Invoice</div>
						<div class="form-body form-horizontal">
							<div class="row m-t-sm">
								<div class="col-sm-12 col-md-4 col-lg-4 ">
									<fieldset>

										<div class="form-group ">
											<label class="col-md-5 control-label">Vessel <span
												style="color: red;"> *</span></label>
											<div class="col-md-6">
												<selectivity list="vesselphcList"
													property="creditnoteAcctData.vessel" id="vessel"
													object="vessel" name="vessel"
													ng-model="creditnoteAcctData.vessel" validation="required"
													friendly-name="vessel" form-name="creditNoteForm"></selectivity>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label">Invoice</label>
											<div class="col-md-6 inputGroupContainer">
												<input type="text"
													data-ng-model="creditnoteAcctData.invoiceNo"
													class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
											</div>
										</div>
										<div class="form-group ">
											<label class="col-md-5 control-label">Pod <span
												style="color: red;"> *</span></label>
											<div class="col-md-6">
												<selectivity list="portphcList"
													property="creditnoteAcctData.pod" id="vessel" object="pod"
													name="pod" ng-model="creditnoteAcctData.pod"
													friendly-name="pod" form-name="creditNoteForm"
													validation="required"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>
								<div class="col-sm-12 col-md-4 col-lg-4 ">
									<fieldset>
										<div class="form-group ">
											<label class="col-md-5 control-label">Voyage <span
												style="color: red;"> *</span></label>
											<div class="col-md-6">
												<selectivity list="voyageList"
													property="creditnoteAcctData.voyage" id="cmbAccountName"
													object="voyage" name="voyage"
													ng-model="creditnoteAcctData.voyage" validation="required"
													friendly-name="voyage" form-name="creditNoteForm"></selectivity>
											</div>
										</div>
										<div class="form-group ">
											<label class="col-md-5 control-label p-l-0">Customer
												<span style="color: red;"> *</span>
											</label>
											<div class="col-md-6">
												<selectivity list="mloList"
													property="creditnoteAcctData.customerCode"
													id="customerCode" object="customerCode" name="customerCode"
													ng-model="creditnoteAcctData.customerCode"
													friendly-name="Customer" form-name="creditNoteForm"
													validation="required"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>
								<div class="col-sm-12 col-md-4 col-lg-4 ">
									<div class="form-group">
										<label class="col-md-5 control-label">Invoice Date </label>
										<div class="col-md-6">
											<ng-bs3-datepicker
												data-ng-model="creditnoteAcctData.invoiceDate"
												id="invoiceDate" name="invoiceDate"
												data-ng-change="checkDatesCL(creditnoteAcctData.invoiceDate)"
												friendly-name="Invoice Date" validation="required" />
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">Pol <span
											style="color: red;"> *</span></label>
										<div class="col-md-6">
											<selectivity list="portphcList"
												property="creditnoteAcctData.pol" id="vessel" object="pol"
												name="pol" ng-model="creditnoteAcctData.pol"
												validation="required" friendly-name="pol"
												form-name="creditNoteForm"></selectivity>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div align="center">
							<div class="row">
								<div class="col-md-12" style="padding-bottom: 1%;">
									<security:authorize access="hasRole('${form_code}_${search}')">
										<button class="btn btn-success" type="button"
											data-ng-click="searchPHCInvoiceDtl();">
											<i class="fa fa-search"></i> Search
										</button>

										<button class="btn btn-info" type="reset"
											class="btn btn-success" ng-click="formreset()">
											<i class="fa fa-undo"> </i>Reset
										</button>
											<a id="THCExport" style="display: none"
											href="filePath/THCInvoiceReport.xlsx"
											download="THCInvoiceReport.xlsx"></a>
										<button class="btn btn-primary" ng-click="exportExcel()">
											<i class="fa fa-download"> </i>Export Excel
										</button>
									</security:authorize>
								</div>
							</div>
						</div>

						<div class=" " st-table="displayedCollection"
							st-safe-src="rowCollection">
							<div class="table-responsive ">
								<table id="dt_basic"
									class="table table-striped table-bordered table-hover dataTable no-footer"
									width="100%" role="grid" aria-describedby="dt_basic_info">
									<thead class="dataTables-Main-Head">
										<tr role="row">
											<th class="width_1"></th>
											<th class="sorting text-center width_8" st-sort="">Invoice
												No</th>
											<th class="sorting text-center width_10" st-sort="">Date</th>
											<th class="sorting text-center width_10" st-sort="">Vessel</th>
											<th class="sorting text-center width_10" st-sort="">Voyage</th>
											<th class="sorting text-center width_10" st-sort="">BL
												No.</th>
											<th class="sorting text-center width_15" st-sort="">Payer</th>
											<th class="sorting text-center width_15" st-sort="">Cust.</th>
											<th class="sorting text-center width_15" st-sort="">Pol</th>

											<th class="sorting text-center width_15" st-sort="">Pod</th>

											<th class="width_15 text-center">Action</th>
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="objListItem in displayedCollection">
											<!-- <td class="width_1" cs-select="objListItem"></td> -->
											<td class="width_1"><label class="i-checks m-b-none">
													<input type="checkbox" ng-model="objListItem.select"
													id="select{{trIndex}}"><i></i>
											</label></td>

											<td class="width_8"><span> <a
													ng-click="viewPHCInvoice(objListItem.phcinvoiceCode)">
														<span tooltip="{{objListItem.phcinvoiceCode}}"
														class="tool-tip-span font-blue"
														ng-bind="objListItem.phcinvoiceCode"></span>
												</a></span></td>
											<td class="width_10" ng-bind="objListItem.phcinvoiceDate"></td>
											<td class="width_10" ng-bind="objListItem.vesselName"></td>

											<td class="width_10" ng-bind="objListItem.voyage"></td>

											<td class="width_10" ng-bind="objListItem.blNo"></td>
											<td class="width_15" ng-bind="objListItem.accountName"></td>
											<td class="width_15" ng-bind="objListItem.mloName"></td>
											<td class="width_10" ng-bind="objListItem.pol"></td>

											<td class="width_10" ng-bind="objListItem.pod"></td>

											<td class="width_15"><select class="input-sm"
												ng-model="objListItem.printList" id="printSelect{{$index}}">
													<option value="both">Both</option>
													<option value="usd">USD</option>
													<option value="local">Local</option>
											</select> <%-- <security:authorize access="hasRole('${form_code}_${send_mail}')"> --%>
												<span class="cursor-pointer padding-left-10 font-blue"><i
													class="icon-envelope red text-success"
													data-ng-click="sendPHCInvoiceMail(objListItem.phcinvoiceCode,objListItem.printList)"></i></span>
												<%-- </security:authorize> --%> <%-- <security:authorize access="hasRole('${form_code}_${print}')"> --%>
												<span
												data-ng-click="printPHCInvoice(objListItem.phcinvoiceCode,objListItem.printList)"
												id="{{objListItem.phcinvoiceCode}}"
												class=" glyphicon glyphicon-print cursor-pointer font-grey padding-left-10"></span>
												<%-- </security:authorize> --%> <security:authorize
													access="hasRole('${form_code}_${delete}')">

													<span class="cursor-pointer  padding-left-10"
														ng-if="objListItem.isLast=='Y'"> <i
														class="fa fa-trash-o text-danger-dker text"
														data-ng-click="deletePHCInvoice(objListItem.phcinvoiceCode,$index)"></i>
													</span>

												</security:authorize></td>
											<%-- <td class="td-actions text-center">
	        <security:authorize access="hasRole('${form_code}_${modify}')">
	        <span class="width_15">
	         <i class="fa fa-pencil text-success text" data-ng-click="editRowBtn(objListItem.phcinvoiceCode)" tooltip="Edit"></i>
	        </span>
	        </security:authorize>
	        <security:authorize access="hasRole('${form_code}_${delete}')">
	        <span class="width_15">
	         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objListItem.phcinvoiceCode,$index)" tooltip="Delete"></i>
	        </span>
	        </security:authorize>
	       </td> --%>
										</tr>
									</tbody>
								</table>
							</div>
							<footer class="panel-footer">
								<!-- <span class="width_10 td-actions b-a r-5x"><i class="fa fa-check text-dark text" data-ng-click="ApproveCreditNote(displayedCollection)" tooltip="Approve"></i></span> -->
								<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
							</footer>
						</div>

					</div>
					
					<!-- THC Invoice End -->
				</div>
			</div>

		</div>
	</div>
</div>
<script type="text/ng-template" id="invoiceMail">
<div class="modal-header"> Are you sure to send Email? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="SendConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>


<script type="text/ng-template" id="invoiceDelete">
<div class="modal-header"> Are you sure to delete Invoice? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="deleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>


