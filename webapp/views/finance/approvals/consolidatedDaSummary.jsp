<script type="text/javascript">
    $(document).ready(function() {
        $(".mnthYear").datepicker({
            dateFormat : 'MM yy',
            changeMonth : true,
            changeYear : true,
            showButtonPanel : true,

            onClose : function(dateText, inst) {
                var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
                var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
                $(this).val($.datepicker.formatDate('MM yy', new Date(year, month, 1)));
            }
        });

        $(".mnthYear").focus(function() {
            $(".ui-datepicker-calendar").hide();
            $("#ui-datepicker-div").position({
                my : "center top",
                at : "center bottom",
                of : $(this)
            });
        });
    });
    $(document).ready(function() {
        $(".mnthYearNew").datepicker({
            dateFormat : 'MM yy',
            changeMonth : true,
            changeYear : true,
            showButtonPanel : true,

            onClose : function(dateText, inst) {
                var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
                var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
                $(this).val($.datepicker.formatDate('MM yy', new Date(year, month, 1)));
            }
        });

        $(".mnthYearNew").focus(function() {
            $(".ui-datepicker-calendar").hide();
            $("#ui-datepicker-div").position({
                my : "center top",
                at : "center bottom",
                of : $(this)
            });
        });
    });
</script>
<style>
.ui-datepicker-calendar {
	display: none;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="consolidatedDaSummaryForm">
				<div class="row" style="padding-right: 51px";>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Agent Name <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="supplierList"
											property="consolidatedDaSummary.supplierCode"
											ng-model="consolidatedDaSummary.supplierCode"
											id="supplierCode" name="supplierCode"
											object="tempDropDownObj" validation="required"
											friendly-name="Supplier"
											form-name="consolidatedDaSummaryForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Company <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="companyList"
											property="consolidatedDaSummary.companyCode"
											ng-model="consolidatedDaSummary.companyCode" id="companyCode"
											name="companyCode" object="tempDropDownObj"
											validation="required" friendly-name="Company"
											form-name="consolidatedDaSummaryForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> From Month &
										Year <span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<div class="input-group input-append date" id="mnthYear">
											<input type="text" class="form-control input-sm"
												name="mnthYears" id="mnthYears"
												ng-model="consolidatedDaSummary.mnthYears"
												friendly-name="FromMonthYear" placeholder='mm/yyyy' /> <span
												class="input-group-addon add-on"><span
												class="glyphicon glyphicon-calendar"></span></span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> To Month & Year
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<div class="input-group input-append date" id="mnthYearNew">
											<input type="text" class="form-control input-sm"
												name="mnthYearsNew" id="mnthYearsNew"
												ng-model="consolidatedDaSummary.mnthYearsNew"
												friendly-name="ToMonthYear" placeholder='mm/yyyy' /> <span
												class="input-group-addon add-on"><span
												class="glyphicon glyphicon-calendar"></span></span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Expenses <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="expensesList"
											property="consolidatedDaSummary.expenseType"
											ng-model="consolidatedDaSummary.expenseType" id="expenseType"
											name="expenseType" object="tempDropDownObj"
											validation="required" friendly-name="expenseType"
											form-name="consolidatedDaSummaryForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<a id="ConsolidatedDASummaryExport" style="display: none"
								href="filePath/ConsolidatedDASummaryExcel.xls"
								download="ConsolidatedDASummaryExcel.xls"></a>
							<a id="ConsolidatedUnbudgetedSummaryExport" style="display: none"
								href="filePath/ConsolidatedUnbudgetedSummaryExcel.xls"
								download="ConsolidatedUnbudgetedSummaryExcel.xls"></a>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-success " type="button"
									ng-click="exportConsolidatedExcel()">
									<i class="fa fa-export"></i>&nbsp;Export Consolidated Excel
								</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>