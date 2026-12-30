<style>
/* New Project View Page Styles */
.view-label {
    font-weight: bold;
    color: #555;
}

.view-value {
    color: #000;
    padding-left: 10px;
}

.book-widget-row {
    margin: auto;
    padding: 20px 0;
}

.form-actions {
    margin-top: 20px;
    border-top: 1px solid #eee;
    padding-top: 20px;
}
</style>

<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md"> <!-- NEW: MARSALINER Wrapper -->
    <div class="panel panel-default panel-default-form">
        
        <!-- NEW: Updated Header Path for Form -->
        <%@include file="/views/layout/panel-header-form.jsp"%>
        
        <div class="panel-body">
            <form name="legalAgreementViewForm" class="form-horizontal" novalidate>
                <div class="row book-widget-row" style="width: 85%; margin: auto;">
                    
                    <!-- Row 1: Claim Type & Document Type -->
                    <div class="col-sm-12">
                        <div class="form-group">
                            <label class="col-md-3 control-label view-label">Claim Type :</label>
                            <div class="col-md-3">
                                <label class="control-label text-left view-value">{{legal.claimTypeName}}</label>
                            </div>
                            
                            <label class="col-md-3 control-label view-label">Document Type :</label>
                            <div class="col-md-3">
                                <label class="control-label text-left view-value">{{legal.documentType}}</label>
                            </div>
                        </div>
                    </div>

                    <!-- Row 2: Mandatory -->
                    <div class="col-sm-12">
                        <div class="form-group">
                            <label class="col-md-3 control-label view-label">Mandatory :</label>
                            <div class="col-md-3">
                                <label class="control-label text-left view-value">{{legal.mandatory}}</label>
                            </div>
                        </div>
                    </div>

                    <!-- Row 3: Created Info -->
                    <div class="col-sm-12">
                        <div class="form-group">
                            <label class="col-md-3 control-label view-label">Created By :</label>
                            <div class="col-md-3">
                                <label class="control-label text-left view-value">{{legal.createdBy}}</label>
                            </div>
                            
                            <label class="col-md-3 control-label view-label">Created Date :</label>
                            <div class="col-md-3">
                                <label class="control-label text-left view-value">{{legal.createdDate}}</label>
                            </div>
                        </div>
                    </div>

                    <!-- Row 4: Modified Info -->
                    <div class="col-sm-12">
                        <div class="form-group">
                            <label class="col-md-3 control-label view-label">Modified By :</label>
                            <div class="col-md-3">
                                <label class="control-label text-left view-value">{{legal.modifiedBy}}</label>
                            </div>
                            
                            <label class="col-md-3 control-label view-label">Modified Date :</label>
                            <div class="col-md-3">
                                <label class="control-label text-left view-value">{{legal.modifiedDate}}</label>
                            </div>
                        </div>
                    </div>

                </div>

                <!-- Footer Actions -->
                <div class="form-actions">
                    <div class="row">
                        <div class="col-md-12 text-center">
                            <button class="btn btn-danger" ng-click="cancel()" type="button">
                                <i class="fa fa-close"></i> Back
                            </button>
                        </div>
                    </div>
                </div>
            </form>
        </div>
    </div>
</div>