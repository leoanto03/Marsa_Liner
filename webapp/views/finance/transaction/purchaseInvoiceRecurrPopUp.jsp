<style>
.toggleBlock-currsor {
	cursor: pointer;
}
 
.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}


.selectivity-dropdown {
    background: #fff;
    border-radius: 4px;
    box-shadow: 0 1px 5px 1px rgba(0, 0, 0, 0.15), 0 10px 16px 0 rgba(0, 0, 0, 0.2);
    position: absolute;
    white-space: nowrap;
    z-index: 1000000;
    min-width: 99px !important;
    /* height: 120px !important; */
    overflow: auto !important;
}
 

.table {
    width: 100%;
    margin-top: 20px;
}

.table th, .table td {
    text-align: center;
    vertical-align: middle;
}

.wrapper-md {
    padding: 15px;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	    max-width: 100%;
    width: 75%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}

/* .ngdialog-content {
    width: 80%;
    max-width: 800px;
} */
 
</style>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
<div class="panel panel-default panel-default-list"
		st-table="displayedCollection1" st-safe-src="rowCollection1">
		<security:authorize access="hasRole('${form_code}_${search}')" var="isSearch" />
		
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
<div class="col-md-5 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" style="font-size: 18px;">
 Recurring  List
  </div>
 
</div>
</div>

<div class="wrapper-md">
    <div class="row">
    </div>
    <div class="row">
        <label class="col-md-4 control-label">PIN COUNT <span style="color: red;">*</span></label>
        <div class="col-md-3">
            <selectivity list="monthList" property="purchaseInvoice.monthCount" name="monthCount"
                         id="monthCount" object="monthCount" validation="required"
                         friendly-name="Voyage" form-name="purchaseInvoiceForm"
                         ng-model="purchaseInvoice.monthCount"></selectivity>
        </div>
    </div>

    <table class="table   dataTable no-footer">
        <thead style="background-color: #e2e2e2;">
            <tr>
                <th class="width_5">Sl. No.</th>
                <th class="width_5">PIN DATE <span style="color: red;">*</span></th>
            </tr>
        </thead>
        <tbody>
            <tr ng-repeat="(trIndex, item) in purchaseInvoice.datetables" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                <td>{{$index + 1}}</td>
                <td>
                
                    <ng-bs3-datepicker data-ng-model="item.puchaseInvoiceDate" 
                                       id="puchaseInvoiceDate{{trIndex}}" name="puchaseInvoiceDate{{trIndex}}" 
                                       friendly-name="{{ 'Row' + $index + '(puchaseInvoiceDate)'}}" />
                </td>
            </tr>
        </tbody>
    </table>
		<br><br><br>
</div>

<div class="model-footer" style="margin-top:47px;padding-left:25%;padding-top:0%;padding-bottom:15px%">
		<div class="col-md-12" style="padding-bottom: 7px;width: 100%;margin-left: 120px;">
								<button class="btn btn-success" type="button" 
									class="btn btn-success"
									ng-click="updateDataPopup()">
									<i class="fa fa-save"></i> Create PIN
								</button>
<button class="btn btn-danger" ng-click="closeUpload1()"><i class="fa fa-close"></i>Cancel</button>
		</div>
		</div>
		
		</div>
		 
	</div>
 
