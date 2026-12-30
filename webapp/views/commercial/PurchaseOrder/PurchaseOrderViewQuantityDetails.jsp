<style type="text/css">
input[type=number]::-webkit-inner-spin-button, input[type=number]::-webkit-outer-spin-button {
    -webkit-appearance: none;
    margin: 0;
}
.textareath {
    resize: vertical;
    max-height: 124px;
}
/* Pop-up size konjam adjust panni irukken */
.ngdialog-content {
    max-width: 80% !important;
    width: 80% !important;
    bottom: 60px !important;
    margin: 2 auto !important;
}
table {
  font-family: arial, sans-serif;
  border-collapse: collapse;
  width: 100%;
}
td, th {
  border: 1px solid #dddddd;
  text-align: left;
  padding: 8px;
}
th {
  background: #42a5f594;
}
tr:nth-child(even) {
  background-color: #dddddd;
}
</style>

<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
    </div>
    <div class="panel-body">
        <form class="form-horizontal" method="POST" name="ProformaDtlBeanForm" novalidate>
            <div class="row book-widget-row">
                <div class="col-sm-12 col-md-12 col-lg-12">
                    
                    <!-- LEFT COLUMN -->
                    <div class="col-sm-6 col-md-6 col-lg-6">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Bunker Confirmation No</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.bunkerConfNo" class="form-control" ng-disabled=true>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Vessel</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.vessel" class="form-control" ng-disabled=true>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Voyage No</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.voyage" class="form-control" ng-disabled=true>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Port</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.port" class="form-control" ng-disabled=true>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">BDN No</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.bndNo" class="form-control" ng-disabled=true>
                                </div>
                            </div>

                            <!-- Uploaded Files Moved Inside Left Column for Better Alignment -->
                            <div class="form-group" ng-if="poQuantityDetails.uploadfiles && poQuantityDetails.uploadfiles.length > 0">
                                <label class="col-md-4 control-label">Uploaded Files</label>
                                <div class="col-md-7" style="padding-top: 7px;">
                                    <div ng-repeat="file in poQuantityDetails.uploadfiles" style="margin-bottom: 5px;">
                                        {{$index + 1}}) 
                                        <a href="javascript:void(0)" ng-click="viewAndDownloadFile(file.filepath, file.filename)" style="color: #009688; text-decoration: none; font-weight: 500;">
                                           {{file.filename}}
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- RIGHT COLUMN -->
                    <div class="col-sm-6 col-md-6 col-lg-6">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Supplier/Trader</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.supplierName" class="form-control" ng-disabled=true>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Physical Supplier</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.phySupplier" class="form-control" ng-disabled=true>
                                </div>
                            </div>                                                
                            <div class="form-group">
                                <label class="col-md-4 control-label">Invoice No.</label>
                                <div class="col-md-7">
                                    <input ng-model="poQuantityDetails.invoiceNo" class="form-control" ng-disabled=true>
                                </div>
                            </div>                                    
                            <div class="form-group">
                                <label class="col-md-4 control-label">Credit Note No</label>
                                <div class="col-md-7">
                                    <textarea ng-model="poQuantityDetails.creditNo" class="form-control textareath" rows="1" ng-disabled=true></textarea>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Verify/Remarks <span style="color: red;">*</span></label>
                                <div class="col-md-7">
                                    <textarea ng-model="poQuantityDetails.verifyRemarks" class="form-control textareath" rows="1"></textarea>
                                </div>
                            </div>
                        </fieldset>
                    </div>
                </div>

                <!-- TABLE SECTION -->
                <div class="col-sm-12 col-md-12 col-lg-12" style="padding-top: 25px;">
                    <div class="table-responsive">
                        <table class="table table-bordered">
                            <thead>
                                <tr>
                                    <th>Bunker Type</th>
                                    <th>Nominated Qty</th>
                                    <th>Delivered Qty</th>
                                    <th>Rate (USD)</th>
                                    <th>Platts Bunkerwire</th>
                                    <th>BW Platt Port</th>
                                    <th>Total</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr ng-if="objItem.bunkerId!='BT000'" ng-repeat="(trIndex,objItem) in poQuantityDetails.rowCollectionDtl">
                                    <td ng-bind="objItem.bunkerType"></td>
                                    <td ng-bind="objItem.qtyReq"></td>
                                    <td ng-bind="objItem.qtySupplied"></td>
                                    <td ng-bind="objItem.amountUnit | number:2"></td>
                                    <td ng-bind="objItem.marketRateDtl"></td>
                                    <td ng-bind="objItem.bwPlattsPort"></td>
                                    <td ng-bind="objItem.total | number:2"></td>
                                </tr>
                                <tr ng-if="objItem.bunkerId=='BT000'" ng-repeat="(trIndex,objItem) in poQuantityDetails.rowCollectionDtl">
                                    <th>Total</th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th ng-bind="objItem.total | number:2" style="color: blue;"></th>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>

            <div class="form-actions">
                <div class="row">
                    <div class="col-md-12 text-center">
                        <button type="button" class="btn btn-success" ng-click="verify(poQuantityDetails)" style="background-color: blue;border-color: blue;">
                            <i class="fa fa-save"></i> Verify
                        </button>
                        <button class="btn btn-danger" type="button" ng-click="cancel()">
                            <i class="fa fa-close"></i> Close
                        </button>
                    </div>
                </div>
            </div>
        </form>
    </div>
</div>