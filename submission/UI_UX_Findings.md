# UI/UX Findings

## Observed from supplied screenshots

1. **Sign-in dialog and form are visually clear.** The modal separates email sign-in from Google sign-in and labels the email/password inputs. The backdrop preserves some homepage context.
2. **Empty submit affordance:** the Sign In button is disabled while both fields are empty. This prevents an empty request, but the screenshot does not show an explanatory message; verify keyboard and screen-reader feedback.
3. **Remember me default:** the checkbox is checked in the empty-form screenshot. Confirm that this is intended and explain the persistence effect near the control, especially on shared devices.
4. **Error feedback:** the invalid-credentials screenshot displays a direct inline rejection message. Verify it is announced to assistive technology and remains associated with the form.
5. **Homepage density:** the screenshots show several promotional cards and floating activity messages around the central content. Check smaller viewport widths and whether these elements obscure the primary actions.
6. **Mobile navigation:** at the captured narrow viewport, primary navigation is behind a menu button. Opening it exposes Colleges, Employers, Jobs, Sign In, and Sign Up in a readable list.

## Not assessed

Keyboard-only navigation, screen-reader semantics, contrast measurements, tablet layouts, cross-browser rendering, and zoom/reflow were not independently exercised. These are recommendations for the next authorized test pass, not confirmed defects.
