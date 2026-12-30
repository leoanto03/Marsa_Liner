<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="TenderCalenderForm" novalidate method="post">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-5 col-md-5 col-lg-5">
      <fieldset>
       
       <div class="form-group">
        <label class="col-md-6 control-label"> T/C Type </label>
        <div class="col-md-6">
         <div class="radio radio-inline  p-l-0">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="tenderCalendar.tenderContract"  value="T">
           <i></i>
           T
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="tenderCalendar.tenderContract" value="C">
           <i></i>
           C
          </label>
         </div>
        </div>
       </div>
        <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
      MLO
        
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="tenderCalendar.customer" 
         maxlength="50" name="customer" validation="required" disabled
          friendly-name="customer" 
           />
        </div>
       </div>
        <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
       Start Date
        
        </label>
        <div class="col-md-6">
         <ng-bs3-datepicker data-ng-model="tenderCalendar.startDate" date-format="DD/MM/YYYY " form-name="TenderCalenderForm" disabled
         name="startDate"  id="startDate" />
        </div>
       </div>
        <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
       End Date
        </label>
        <div class="col-md-6">
           <ng-bs3-datepicker data-ng-model="tenderCalendar.endDate" date-format="DD/MM/YYYY " form-name="TenderCalenderForm" disabled
         name="endDate"  id="endDate" />
        </div>
       </div>
      
       
       
      </fieldset>
     </div>
     <div class="col-sm-5 col-md-5 col-lg-5">
      <fieldset>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Review Date
        
        </label>
        <div class="col-md-6">
        <ng-bs3-datepicker data-ng-model="tenderCalendar.revalidDate" date-format="DD/MM/YYYY " form-name="TenderCalenderForm" disabled
         name="revalidDate"  id="revalidDate" />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
      Contact Person
       
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="tenderCalendar.contactPerson" 
         maxlength="50" name="contactPerson" validation="required" disabled
          friendly-name="contactPerson" 
           />
        </div>
       </div>
        <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
    Email Address
         
        </label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm " ng-model="tenderCalendar.emailAddress" 
         maxlength="50" name="emailAddress" validation="required" disabled
          friendly-name="emailAddress" 
           />
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
Remarks
         
        </label>
        <div class="col-md-6">
         <textarea class="form-control input-sm " ng-model="tenderCalendar.remarks" 
         maxlength="50" name="remarks"  disabled
          friendly-name="remarks" >
          </textarea>
        </div>
       </div>
      
      
       
      
      </fieldset>
     </div>
     </div>
    
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       
       
       <button class="btn btn-danger" type="reset" class="btn btn-success"  ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>