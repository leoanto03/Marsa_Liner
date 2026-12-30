<style>
.multiselect {
	width: 179px
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default panel-default-form">
			<!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Sales & Marketing</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Pricing</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Modify Quotation Surcharge</a>
    </li>
   </ol> -->
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Service</label>
								<div class="col-md-7">
									<!-- <selectivity list="sectorList" property="sector" id="sector_id" object="quotation.sector"></selectivity> -->
									<select ng-model="quotation.sector" multiple="multiple"
										id="sector" name="sector"
										ng-options="option.id as option.text for option in sectorList"></select>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">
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
								<label class="col-md-4 control-label">POL ISO</label>
								<div class="col-md-7">
									<!-- <select ng-model="custCategory" multiple="multiple" id="custCategory_id" name="custCategory_id" ng-options="option.id as option.text for option in custCategoryList"></select> -->
									<selectivity list="portIsoList"
										property="quotation.polIso" id="polIso"
										ng-model="quotation.polIso"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POL</label>
								<div class="col-md-7">
									<select ng-model="quotation.pol" multiple="multiple" id="pol"
										name="pol" ng-options="opt.id as opt.text for opt in polList"></select>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label">Customer Category</label>
								<div class="col-md-7">
									<!-- <select ng-model="custCategory" multiple="multiple" id="custCategory_id" name="custCategory_id" ng-options="option.id as option.text for option in custCategoryList"></select> -->
									<selectivity list="custCategoryList"
										property="quotation.custCategory" id="custCategory_id"
										ng-model="quotation.custCategory"></selectivity>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-4 control-label">Quotation
									Type</label>
								<div class="col-md-7">
									<selectivity list="quotationTypeList"
										property="quotation.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="quotation.quotationType"
										object="quotationType" friendly-name="Quotation Type"
										validation="required" form-name="quotationForm" ></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-3 control-label">Surcharge</label>
								<div class="col-md-7">
									<selectivity list="surchargeList"
										property="quotation.surcharge" id="surcharge_id"
										ng-model="quotation.surcharge" ></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-3 control-label">Valid To </label>
								<div class="col-md-7 inputGroupContainer">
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
							<div class="form-group">
								<label class="col-md-3 control-label">POD ISO</label>
								<div class="col-md-7">
									<!-- <select ng-model="custCategory" multiple="multiple" id="custCategory_id" name="custCategory_id" ng-options="option.id as option.text for option in custCategoryList"></select> -->
									<selectivity list="portIsoList"
										property="quotation.podIso" id="podIso"
										ng-model="quotation.podIso"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-3 control-label">POD</label>
								<div class="col-md-7">
									<select ng-model="quotation.pod" multiple="multiple" id="pod"
										name="pod" ng-options="opod.id as opod.text for opod in podList"></select>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-3 control-label">Customer</label>
								<div class="col-md-7">
									<select ng-model="quotation.cust" multiple="multiple" id="cust"
										name="cust"
										ng-options="option.id as option.text for option in custList"></select>
									<!-- <div id="custList" class="selectivity-input example-input selectivity-slot   pod_sel ">
          <div class="selectivity-single-select">
           <input type="text" class="selectivity-single-select-input  " ng-model="quotation.cust">
           <div class="selectivity-single-result-container">
            <div class="selectivity-placeholder"></div>
           </div>
           <i class="fa fa-sort-desc selectivity-caret"></i>
          </div>
         </div> -->
								</div>
							</div>

							<!--        <div class="form-group"> -->
							<!--         <label class="col-md-3 control-label">Customer</label> -->
							<!--         <div class="col-md-7"> -->
							<!--         <selectivity list="custList" property="quotation.cust" id="cust_id" ng-model="quotation.cust"></selectivity> -->
							<!--         </div> -->
							<!--        </div> -->

						</fieldset>
					</div>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<security:authorize access="hasRole('${form_code}_${add}')">
											<button class="btn btn-success"
												ng-click="searchInsert(quotation)" type="button">Insert</button>
										</security:authorize>
										<security:authorize access="hasRole('${form_code}_${modify}')">
											<button class="btn btn-primary"
												ng-click="searchModify(quotation)" type="button">Modify</button>
										</security:authorize>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
