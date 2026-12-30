<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7 input-group">
									<selectivity list="mloList" property="quotation.mlo"
										id="mlo_id" ng-model="quotation.mlo"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('MLO')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Category</label>
								<div class="col-md-7 input-group">
									<selectivity list="categoryList" property="quotation.category"
										id="category_id" ng-model="quotation.category"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('CATEGORY')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Shipment</label>
								<div class="col-md-7 input-group">

									<selectivity list="termsofshipmentList"
										property="quotation.termsofshipment" id="shipment_id"
										ng-model="quotation.termsofshipment"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('shipment')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>

							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7 input-group">
									<selectivity list="port" property="quotation.pol" id="pol_id"
										ng-model="quotation.pol"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('POL')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7 input-group">
									<selectivity list="port" property="quotation.pod" id="pod_id"
										ng-model=quotation.pod></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('POD')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotation.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="text-center">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="button" id="search12"
									tooltip="Search" ng-click="search()">
									<i class="fa fa-search"></i> Search
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-info" type="button" id="rateComparebut"
									tooltip="Search" ng-click="rateCompare()">
									<i class="fa fa-search"></i> Rate Compare
								</button>
							</security:authorize>

							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="button" id="search12"
									tooltip="Search" ng-click="sendmail()">Send Mail</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-primary" type="button"
									id="excelexportbut" tooltip="Search" ng-click="exportexcel()">
									Export Excel</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" tooltip="Reset"
								ng-click="resetData()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<a id="tbexcelExport" style="display: none"
								href="filePath/Raterpt.xlsx" download="Raterpt.xlsx"></a>
						</div>
					</div>
				</div>

				<div class="wrapper-md">
					<div class="panel panel-default panel-default-form">

						<div class="col-sm-12 col-md-12 col-lg-12">
							<br>
						</div>
						<!--   <scrollable-table watch="rowdata"> -->
						<div style="width: 100%; height: 400px; overflow: auto;">
							<table class="table table-striped table-bordered">
								<thead>
									<tr>


										<th>SL.No</th>
										<th>CUSTOMER</th>
										<th>PAYER</th>
										<th>POL</th>
										<th>POD</th>
										<th>Shipment</th>
										<th>OFM20</th>
										<th ng-if="companydetails.text!='C0001'">THCM20</th>
										<th>OFM40</th>
										<th ng-if="companydetails.text!='C0001'">THCM40</th>
										<th>OFD20</th>
										<th ng-if="companydetails.text!='C0001'">THCD20</th>
										<th>OFD40</th>
										<th ng-if="companydetails.text!='C0001'">THCD40</th>
										<th>OFR20</th>
										<th>OFR40</th>
										<th>IMCOD20</th>
										<th>IMCOD40</th>
										<th>CBRD20</th>
										<th>CBRD40</th>
										<th>OOGD20</th>
										<th>OOGD40</th>
										<th>EWRID20</th>
										<th>EWRID40</th>
										<th>QUOT#</th>
										<th>CUSTOMER TYPE</th>
										<th>CREDIT CATEGORY</th>
										<th>CATEGORY</th>
										<th>VALID FROM</th>
										<th>VALID TILL</th>
										<th colspan=5>REMARKS</th>

									</tr>
								</thead>
								<tbody>



									<tr ng-repeat="response in rowdata">
										<td>{{$index+1}}</td>
										<td>{{response.company_NAME}}</td>
										<td>{{response.payer}}</td>
										<td>{{response.pol}}</td>
										<td>{{response.pod}}</td>
										<td>{{response.termsofshipment}}</td>
										<td>{{response.ofm20}}</td>
										<td ng-if="companydetails.text!='C0001'">{{response.thcM20}}</td>
										<td>{{response.ofm40}}</td>
										<td ng-if="companydetails.text!='C0001'">{{response.thcM40}}</td>
										<td>{{response.ofd20}}</td>
										<td ng-if="companydetails.text!='C0001'">{{response.thcD20}}</td>
										<td>{{response.ofd40}}</td>
										<td ng-if="companydetails.text!='C0001'">{{response.thcD40}}</td>
										<td>{{response.ofr20}}</td>
										<td>{{response.ofr40}}</td>
										<td>{{response.imcod20}}</td>
										<td>{{response.imcod40}}</td>
										<td>{{response.cbrd20}}</td>
										<td>{{response.cbrd40}}</td>
										<td>{{response.oogldn20}}</td>
										<td>{{response.oogldn40}}</td>
										<td>{{response.ewrildn20}}</td>
										<td>{{response.ewrildn40}}</td>
										<td>{{response.quotation_NO}}</td>
										<td>{{response.customertype}}</td>
										<td>{{response.credit_CATEGORY}}</td>
										<td>{{response.category}}</td>
										<td>{{response.valid_FROM}}</td>
										<td>{{response.valid_TILL}}</td>
										<td colspan=5>{{response.remarks}}</td>

									</tr>

								</tbody>
							</table>
						</div>

						<!--   </scrollable-table> -->
			</form>
			<div class="row ">
				<div class="col-md-12 text-center"></div>
			</div>
		</div>
	</div>

</div>
</div>
</div>

