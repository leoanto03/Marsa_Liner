
<html >


  <body>
 


<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="TenderCalenderForm" novalidate method="post">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-5 col-md-5 col-lg-5">
      <fieldset>
         	<div class="form-group" >
			 <label for="inputPassword" class="control-label col-md-6 col-lg-6">
      Vessel
         <span style="color: red;">*</span>
        </label>
				<div class="col-md-6">
											<selectivity list="vesselList"
												property="drydock.vessel"
											id="vessel" ng-model="drydock.vessel" name="vessel"
											validation="required" friendly-name="Vessel"
											form-name="TenderCalenderForm"></selectivity>
										</div>
									</div>
        <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
       Built Year
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
         <ng-bs3-datepicker data-ng-model="drydock.builtyr" date-format="DD/MM/YYYY "
          form-name="TenderCalenderForm"
         name="builtyr"  id="builtyr"  validation="required"
          friendly-name="Built Year" />
        </div>
       </div>
<!--         <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
       End Date
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
           <ng-bs3-datepicker data-ng-model="tenderCalendar.endDate" date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
         name="endDate"  id="endDate" validation="required"
          friendly-name="End Date"/>
        </div>
       </div> -->
         <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Is DD at Scrap Age
         <span style="color: red;">*</span>
        </label>
      <div class="col-md-6" class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" name="drydock" ng-model="drydock.scrapage"
            ng-true-value="'true'" ng-false-value="'false'">
           <i></i>
          </label>
         </div>
       </div>
              <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     NSF Financed
         <span style="color: red;">*</span>
        </label>
       <div class="col-md-6" class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" name="drydock" ng-model="drydock.nsnfinanced" ng-true-value="'true'" ng-false-value="'false'">
           <i></i>
          </label>
         </div>
       </div>
              <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Monthly Reserve
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="monthlyreserve" property="drydock.monthlyreserve" id="monthlyreserve"
										name="monthlyreserve" ng-model="drydock.monthlyreserve"
								
										friendly-name="Monthly Reserve" form-name="TenderCalenderForm">
        </div>
       </div>
              <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Days to DryDock
        <!--  <span style="color: red;">*</span> -->
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="daystodrydock" property="drydock.daystodrydock" id="daystodrydock"
										name="daystodrydock" ng-model="drydock.daystodrydock" 
									
										friendly-name="Days To DryDock" form-name="TenderCalenderForm" readonly>
        </div>
       </div>
           <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Month to DryDock
       <!--   <span style="color: red;">*</span> -->
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="monthstodrydock" property="drydock.monthstodrydock" id="monthstodrydock"
										name="monthstodrydock" ng-model="drydock.monthstodrydock"  validation="required"
										friendly-name="Months To DryDock" form-name="TenderCalenderForm" readonly>
        </div>
       </div>
           <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Reserve for this Month
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="reserveforthismonth" property="drydock.reserveforthismonth" 
										id="reserveforthismonth"  validation="required"
										name="reserveforthismonth" ng-model="drydock.reserveforthismonth"
									friendly-name=" Reserve for this Month" form-name="TenderCalenderForm">
        </div>
       </div>
       
       
      </fieldset>
     </div>
     <div class="col-sm-5 col-md-5 col-lg-5">
      <fieldset>
            <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Size
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="size" property="drydock.size" id="size"
										name="size" ng-model="drydock.size"  validation="required"
										friendly-name="Size" form-name="TenderCalenderForm">
        </div>
       </div>
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Next Due
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
        <ng-bs3-datepicker data-ng-model="drydock.nextdueyr" date-format="DD/MM/YYYY " 
        form-name="TenderCalenderForm"  data-ng-change="checkDatesCL(drydock)"
         name="nextdueyr"  id="nextdueyr" validation="required"
          friendly-name="Next Due"/>
        </div>
       </div>

       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Approx.Budget
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="budget" property="drydock.budget" id="budget"  ng-keyup="calculateTotalAmount()"
										name="budget" ng-model="drydock.budget"  validation="required"
										friendly-name="Approx.Budget" form-name="TenderCalenderForm">
        </div>
       </div>
              <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     BWTS To Be Installed
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
        <selectivity list="bwtsList" name="bwtstobeinstalled" property="drydock.bwtstobeinstalled" id="bwtstobeinstalled"
										name="bwtstobeinstalled" ng-model="drydock.bwtstobeinstalled"  validation="required"
										friendly-name="BWTS To Be Installed" form-name="TenderCalenderForm"></selectivity>
           
        </div>
       </div>
              <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     BWTS Budget
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="bwtsbudget" property="drydock.bwtsbudget" id="bwtsbudget"  ng-keyup="calculateTotalAmount()"
										name="bwtsbudget" ng-model="drydock.bwtsbudget"  validation="required"
										friendly-name="BWTS Budget" form-name="TenderCalenderForm">
        </div>
       </div>
              <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">
     Total Budget	
       <!--   <span style="color: red;">*</span> -->
        </label>
        <div class="col-md-6">
             <input type="text" class="form-control input-sm"
										name="totalbudget" property="drydock.totalbudget" id="totalbudget"  ng-keyup="calculateTotalAmount()"
										name="totalbudget" ng-model="drydock.totalbudget" 
										friendly-name="TOtal Budget" form-name="TenderCalenderForm" readonly>
        </div>
       </div>
       
       
 
       
       
       
       
       
       
       
       
       
 
   
      
      </fieldset>
     </div>
       
      
     
   
     </div>
    
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button"  ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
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
  </body>

</html>