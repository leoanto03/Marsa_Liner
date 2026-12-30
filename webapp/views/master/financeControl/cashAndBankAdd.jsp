<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Master</a>
    </li>
    <li>
     <a x-ui-sref="app.master.financeControl">Finance Control</a>
    </li>
    <li>
     <a x-ui-sref="app.master.financeControl.cashandBank">Cash & Bank</a>
    </li>
    <li ng-if="!cashandValidateBankData.isEdit">
     <a x-ui-sref="">Add</a>
    </li>
    <li ng-if="cashandValidateBankData.isEdit">
     <a x-ui-sref="">Edit</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <section widget-grid id="widget-grid">
    <div class="row">
     <article class="col-sm-12">
      <div class="panel-body">
       <form class="form-horizontal" name="cashandbankForm" novalidate method="post"
        >
        <div class="row">
         <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
          <fieldset>
           <div class="form-group " ng-if="cashandValidateBankData.bankCodeEdit">
            <label class="col-md-4 control-label">
             Bank Code
             <span style="color: red;"></span>
            </label>
            <label class="col-md-1 control-label" ng-if="cashandValidateBankData.isEdit">{{cashandBankData.bankCode}}</label>
            <div class="col-md-5">
             <input type="text" class="form-control input-sm" name="bankCode" ng-model="cashandBankData.bankCode"
              ng-if="!cashandValidateBankData.isEdit">
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             Name of Bank
             <span style="color: red;"> *</span>
            </label>
            <label class="col-md-1 control-label" ng-if="cashandValidateBankData.isEdit">{{cashandBankData.bankName}}</label>
            <div class="col-md-5">
             <!-- <input type="text" class="form-control input-sm" name="bankName" ng-model="cashandBankData.bankName"
              ng-if="!cashandValidateBankData.isEdit" validation="required" friendly-name="Name of Bank" /> -->
              <input type="text" class="form-control input-sm" id="txtBankName" name="bankName"  ng-model="cashandBankData.bankName" 
				validation="required" friendly-name="Bank Name" form-name="cashandbankForm" ng-if="!cashandValidateBankData.isEdit"
				typeahead="ac.bankName as ac.bankName for ac in bankList| filter:$viewValue |limitTo:10"  
				typeahead-min-length='1' typeahead-input-formatter="fetchSelectedBankName($model,cashandBankData)"/>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             Branch Name
             <span style="color: red;"> *</span>
            </label>
            <label class="col-md-1 control-label" ng-if="cashandValidateBankData.isEdit">{{cashandBankData.branchName}}</label>
            <div class="col-md-5" >
             <input type="text" class="form-control input-sm" name="branchName" ng-model="cashandBankData.branchName"
              ng-if="!cashandValidateBankData.isEdit" validation="required" friendly-name="Branch Name">
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             Address
            </label>
            <div class="col-md-5">
             <!--   <input type="text" class="form-control" name="accountNumber" ng-model="cashandBankData.bankName" required> -->
             <textarea rows="5" cols="35" class="form-control input-sm resize-none" name="address" ng-model="cashandBankData.address"></textarea>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             Account No
            </label>
            <div class="col-md-5">
             <input type="text" class="form-control input-sm" name="accountNumber"
              ng-model="cashandBankData.accountNumber">
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             Cheque No
            </label>
            <div class="col-md-5">
             <input type="text" class="form-control input-sm" name="chequeNumber" ng-model="cashandBankData.chequeNumber">
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-4 control-label">
             Account Head
              <span style="color: red;"> *</span>
            </label>
            <div class="col-md-5">
             <selectivity list="accountHeadList" property="cashandBankData.accountheadCode" ng-model="cashandBankData.accountheadCode" id="accountheadCode" name="accountheadCode"  form-name="cashandbankForm"
               validation="required" friendly-name="Account Head"></selectivity>
            </div>
           </div>
          </fieldset>
         </div>
        </div>
        <div class="form-actions">
         <div class="row">
          <div class="col-md-12">
           <button class="btn btn-success" ng-if="!cashandValidateBankData.isEdit" type="button"  ng-click="save(cashandbankForm,cashandBankData)">
            <i class="fa fa-save"></i>
            Save
           </button>
           <button class="btn btn-success" ng-if="cashandValidateBankData.isEdit" type="button"  ng-click="update(cashandbankForm,cashandBankData)">
            <i class="fa fa-save"></i>
            Update
           </button>
           <button class="btn btn-primary" type="reset" ng-click="reset()">
            <i class="fa fa-undo"></i>
            Reset
           </button>
           <button class="btn btn-danger" ng-click="cancelCashandBank()" type="button">
            <i class="fa fa-close"></i>
            Cancel
           </button>
          </div>
         </div>
        </div>
       </form>
      </div>
     </article>
    </div>
   </section>
  </div>
 </div>
</div>
